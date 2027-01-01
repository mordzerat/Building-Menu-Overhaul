package kaysaar.bmo.buildingmenu;

import com.fs.starfarer.api.EveryFrameScript;
import com.fs.starfarer.api.GameState;
import com.fs.starfarer.api.Global;
import com.fs.starfarer.api.SettingsAPI;
import com.fs.starfarer.api.campaign.SectorAPI;
import java.lang.reflect.Proxy;
import java.util.List;

/** Run with -ea. Add the "jobs" argument to simulate paused campaign frames with xCORE. */
public class IndustrySearchTest {
    public static void main(String[] args) throws InterruptedException {
        var rows = List.of(List.of("Heavy Industry", "Orbital Works", "Works"),
                List.of("Spaceport"), List.of("Orbital Workz"), List.<String>of(), List.of("Megaport"));
        assert IndustrySearch.find(rows, "wOrKs").equals(List.of(0));
        assert IndustrySearch.find(rows, "Orbital Wurks").equals(List.of(0, 2));
        assert IndustrySearch.find(rows, "port").equals(List.of(1, 4));
        assert IndustrySearch.find(rows, "No such industry").isEmpty();
        assert IndustrySearch.submit(rows, "port") == null : "inactive queue";
        if (args.length == 0) return;

        EveryFrameScript frame = campaign();
        IndustrySearch old = IndustrySearch.submit(rows, "works");
        old.cancel();
        IndustrySearch latest = IndustrySearch.submit(rows, "port");
        for (int i = 0; i < 2000 && latest.matches == null; i++) {
            frame.advance(0);
            Thread.sleep(1);
        }
        assert latest.ready() && List.of(1, 4).equals(latest.matches);
        assert old.matches == null : "cancelled search completed";
        IndustrySearch delayed = IndustrySearch.submit(rows, "port");
        Thread.sleep(110);
        assert delayed.ready() && delayed.matches == null : "late search must permit local fallback";
        delayed.cancel();
    }

    private static EveryFrameScript campaign() {
        var loader = SettingsAPI.class.getClassLoader();
        Global.setSettings((SettingsAPI) Proxy.newProxyInstance(loader, new Class<?>[]{SettingsAPI.class},
                (proxy, method, args) -> switch (method.getName()) {
                    case "getCurrentState" -> GameState.CAMPAIGN;
                    case "getGameVersion" -> "0.98.5a-RC10";
                    case "getInt" -> 0;
                    case "getBoolean" -> true;
                    default -> throw new AssertionError(method);
                }));
        EveryFrameScript[] frame = new EveryFrameScript[1];
        Global.setSector((SectorAPI) Proxy.newProxyInstance(loader, new Class<?>[]{SectorAPI.class},
                (proxy, method, args) -> {
                    if (method.getName().equals("addTransientScript")) frame[0] = (EveryFrameScript) args[0];
                    else if (!method.getName().equals("removeTransientScriptsOfClass")) throw new AssertionError(method);
                    return null;
                }));
        System.setProperty("xcore.status", "off: standalone Jobs API test");
        new xcore.XCorePlugin().onGameLoad(true);
        frame[0].advance(0);
        return frame[0];
    }
}
