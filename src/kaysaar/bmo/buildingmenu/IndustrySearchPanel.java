package kaysaar.bmo.buildingmenu;

import ashlib.data.plugins.misc.AshMisc;
import com.fs.starfarer.api.Global;
import com.fs.starfarer.api.campaign.CustomUIPanelPlugin;
import com.fs.starfarer.api.input.InputEventAPI;
import com.fs.starfarer.api.ui.*;

import java.util.ArrayList;
import java.util.List;

public class IndustrySearchPanel implements CustomUIPanelPlugin {
    IndustryTable tableInstance;
    TextFieldAPI textField;
    CustomPanelAPI mainPanel;
    String prevString = "";
    private IndustrySearch pending;
    public IndustrySearchPanel (float width, float height, IndustryTable instance){
        this.tableInstance = instance;
        mainPanel = Global.getSettings().createCustom(width,height,this);
        TooltipMakerAPI tooltip = mainPanel.createUIElement(width,height,false);
        textField = tooltip.addTextField(width,height,Fonts.DEFAULT_SMALL,0f);
        textField.setColor(tableInstance.market.getFaction().getBrightUIColor());
        textField.setBgColor(tableInstance.market.getFaction().getDarkUIColor());
        textField.setBorderColor(tableInstance.market.getFaction().getDarkUIColor());
        mainPanel.addUIElement(tooltip).inTL(0,0);

    }

    public CustomPanelAPI getMainPanel() {
        return mainPanel;
    }

    @Override
    public void positionChanged(PositionAPI position) {

    }

    @Override
    public void renderBelow(float alphaMult) {

    }

    @Override
    public void render(float alphaMult) {

    }

    @Override
    public void advance(float amount) {
        if (textField == null) return;
        String text = textField.getText();
        String query = AshMisc.isStringValid(text) ? text : "";
        if (!prevString.equals(query)) {
            cancelSearch();
            prevString = query;
            if (query.isEmpty()) {
                tableInstance.recreateOldListBasedOnPrevSort();
                return;
            }
            if (tableInstance.copyOfButtons.size() >= 32 && Global.getSettings().getModManager().isModEnabled("xcore")) {
                pending = IndustrySearch.submit(snapshotNames(), query);
            }
        } else if (pending == null) {
            return;
        }

        if (pending != null && !pending.ready()) return;
        List<Integer> matches = pending == null ? null : pending.matches;
        cancelSearch();
        tableInstance.dropDownButtons.clear();
        if (matches == null) {
            tableInstance.dropDownButtons.addAll(BuildingMenuMisc.searchIndustryByName(tableInstance.copyOfButtons, query, 2));
        } else {
            for (int index : matches) tableInstance.dropDownButtons.add(tableInstance.copyOfButtons.get(index));
        }
        tableInstance.recreateTable();
    }

    // copyOfButtons keeps its original order for the lifetime of this dialog.
    private List<List<String>> snapshotNames() {
        List<List<String>> rows = new ArrayList<>();
        for (DropDownButton button : tableInstance.copyOfButtons) {
            List<String> names = new ArrayList<>();
            if (button instanceof IndustryDropDownButton industry) {
                if (industry.mainSpec != null) names.add(industry.mainSpec.getName());
                if (button.droppableMode && industry.subSpecs != null) {
                    for (var spec : industry.subSpecs) names.add(spec.getName());
                }
            }
            rows.add(List.copyOf(names));
        }
        return List.copyOf(rows);
    }

    private void cancelSearch() {
        if (pending != null) pending.cancel();
        pending = null;
    }

    @Override
    public void processInput(List<InputEventAPI> events) {

    }

    @Override
    public void buttonPressed(Object buttonId) {

    }
}
