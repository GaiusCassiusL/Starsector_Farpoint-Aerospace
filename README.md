# Farpoint Aerospace

Inspired by the Apogee and other survey vessels, Farpoint Aerospace 0.21.27 adds eighteen ships and two carrier wings to Starsector 0.98a-RC8. All use vanilla weapons. Each ship has Standard, Expedition, and Combat loadouts and carries Farpoint Expedition Architecture to reduce fuel use, monthly maintenance, and sensor profile.

| Ship | Role | DP | OP | Ship system |
| --- | --- | ---: | ---: | --- |
| Relay | Priority courier | 2 | 26 | Maneuvering Jets |
| Caliper | Survey frigate | 5 | 40 | Survey Burst |
| Capstan | Salvage tug | 6 | 42 | Maneuvering Jets |
| Dewpoint | Cryogenic fuel tanker | 4 | 38 | Flare Launcher |
| Causeway | Modular freighter | 6 | 55 | Flare Launcher |
| Hearth | Personnel transport | 9 | 52 | Active Flare Launcher |
| Cradle | Fleet repair tender | 11 | 65 | Maintenance Field |
| Cobalt | Beam support cruiser | 15 | 105 | Survey Burst |
| Osprey | Fast attack cruiser | 16 | 110 | High Energy Focus |
| Pinion | Pursuit cruiser | 17 | 110 | Plasma Jets |
| Rift | Flanking cruiser | 18 | 110 | Phase Skimmer |
| Meridian | Reconnaissance cruiser | 22 | 135 | Survey Burst |
| Asterion | Heavy cruiser | 28 | 180 | Maneuvering Jets |
| Foundry | Mobile refinery | 16 | 90 | Damper Field |
| Headwater | Cryogenic supertanker | 18 | 110 | Active Flare Launcher |
| Portage | Heavy supply transport | 30 | 140 | Reserve Deployment |
| Breakwater | Escort battleship | 52 | 255 | Maintenance Field |
| Rampart | Line battleship | 56 | 290 | High Energy Focus |

## Testing the light cruisers

With Console Commands enabled, run each line separately in a test campaign. Replace `_standard` with `_Combat` or `_Expedition` to try the alternate fits.

```text
addship fpa_osprey_standard
addship fpa_pinion_standard
addship fpa_rift_standard
addship fpa_cobalt_standard
```

- **Osprey** concentrates three medium energy turrets on its bow. Trigger High Energy Focus just before firing the Phase Lance.
- **Pinion** carries three medium turrets down the spine. Use Plasma Jets to run down a target or open distance while the ship sheds flux.
- **Rift** can skip across an enemy flank. Point the bow at the target to bring both small hardpoints into play alongside the medium turrets.
- **Cobalt** uses Advanced Optics to engage at range. Survey Burst helps it keep pace with fast escorts and briefly extends weapon range.

## Preparing an expedition

Relay can deliver urgent cargo with a low sensor profile. Dewpoint carries 800 fuel before hullmods and has Solar Shielding for close approaches to stars. Hearth can carry 1,200 people before hullmods.

Cradle coordinates repairs to nearby allied weapons and engines during combat using the same Maintenance Field as Breakwater. Foundry processes wreckage through a capital Salvage Gantry, increasing common resources recovered during salvage. It has 1,150 base cargo capacity. It does not consume ore from fleet cargo.

Headwater carries 5,000 fuel and Portage carries 5,500 cargo before hullmods. Their Standard and Expedition loadouts increase those capacities with Auxiliary Fuel Tanks and Expanded Cargo Holds, respectively. Both have a base maximum burn of 6.

Caliper carries Surveying Equipment to reduce survey costs. Both Caliper and Meridian have High Resolution Sensors, and Meridian adds an ECM Package. Survey Burst briefly increases speed, maneuverability, and weapon range.

Capstan combines a Salvage Gantry with a Drive Field Stabilizer. The stabilizer adds one point of fleet burn and increases the tug's sensor profile. Causeway carries 850 cargo before hullmods and covers its approaches with flares and point defense.

Asterion can turn its forward batteries into line with Maneuvering Jets. Rampart uses High Energy Focus to boost its energy weapons. Breakwater screens the formation with flak and point defense. Keep allied ships within 1,100 units of Breakwater during Maintenance Field for damage reduction and faster weapon and engine repairs.

## Carrier wings

Relay, Capstan, Dewpoint, Causeway, Hearth, Cradle, Foundry, and Headwater each have one permanent bay fitted with a Swift interceptor wing. Portage has two permanent bays. Its Standard and Expedition fits carry two Swift wings, while Combat pairs a Swift wing with a Petrel bomber wing. Reserve Deployment temporarily reinforces Portage's wings.

You can swap wings in refit. Switching from Swifts to Petrels costs 5 additional OP per wing.

| Wing | Craft | OP | Armament per craft |
| --- | ---: | ---: | --- |
| Swift interceptor | 4 | 8 | Fighter IR Pulse Laser and PD Laser |
| Petrel torpedo bomber | 2 | 13 | One Atropos torpedo per sortie |

## Availability

Independents and Tri-Tachyon have access to the ships and wings. The Expedition Systems Package unlocks all thirteen subcapital ships and both wings. The Capital Systems Package unlocks Breakwater, Rampart, Foundry, Headwater, and Portage.

## Installation and saves

Close Starsector and move any older Farpoint folder out of `Starsector/mods/` before extracting `Farpoint_Aerospace_0.21.27.zip` there. The archive contains its own mod folder. Enable Farpoint Aerospace 0.21.27 in the launcher.

If you download the source from GitHub, place the folder containing `mod_info.json` directly inside `Starsector/mods/`. The Java sources load in the game without a separate build step.

Start a new campaign for this build. Older saves can reference removed ships, weapons, and scripts. Keep the previous build with any campaigns that depend on it.

See [technical notes](docs/CURRENT_TECHNICAL_STATUS.md) for loadouts and validation.
