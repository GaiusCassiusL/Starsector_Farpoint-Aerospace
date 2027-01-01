# Farpoint Aerospace

![Farpoint Aerospace ships in formation](docs/farpoint-fleet.png)

Farpoint Aerospace 1.1.0 adds 23 ships, two fighter wings, and the three-tier Redoubt orbital station to Starsector 0.98a-RC8. Inspired by the Apogee and other survey vessels, the fleet uses vanilla weapons. Each ship has Standard, Expedition, and Combat loadouts and carries Farpoint Expedition Architecture to reduce fuel use, monthly maintenance, and sensor profile.

## Testing the five new ships

In a test campaign with Console Commands enabled, run one line at a time. For alternate loadouts, replace `_standard` with `_Combat` or `_Expedition`.

```text
addship fpa_pavise_standard
addship fpa_shear_standard
addship fpa_quarrel_standard
addship fpa_horizon_standard
addship fpa_polaris_standard
```

- **Pavise** covers a convoy with two widely spaced ballistic turrets. Use Accelerated Ammo Feeder when both turrets bear on the same target.
- **Shear** uses Plasma Burn to close the gap for its paired energy weapons. Leave room to turn after the pass.
- **Quarrel** carries a large energy turret on the starboard bow. On Standard, let the portside Hypervelocity Driver pressure shields before triggering High Energy Focus.
- **Horizon** carries six large mounts. Keep damaged escorts within 1,100 units to benefit from Maintenance Field.
- **Polaris** uses Survey Burst to bring its three large centerline turrets to bear. Its two survey dishes sit ahead of the missile batteries.

Both survey battleships have built-in High Resolution Sensors and Surveying Equipment. Their starting deployment costs are 72 DP for Horizon and 64 DP for Polaris.

## Building a Redoubt

At a colony with a working spaceport and no existing orbital station, open the construction menu and select **Orbital Station → Farpoint Redoubt**. Upgrade the completed station twice through the colony screen. The Redoubt uses the same construction costs, build times, and upkeep settings as the corresponding high-tech stations. No blueprint is required.

| Tier | Build time | Heavy energy mounts | Point defense | Fighter complement |
| --- | ---: | ---: | ---: | --- |
| I · Orbital Station | 90 days | 6 | 0 | None |
| II · Battlestation | 120 days | 6 | 12 | 2 Swift wings, 1 Petrel wing |
| III · Star Fortress | 180 days | 9 | 21 | 3 Swift wings, 3 Petrel wings |

Each tier has three separately shielded gun platforms. The two upper tiers add three destructible hangar modules. The Star Fortress also deploys Gargoyle defense drones. The table shows the preset loadouts. Starsector may substitute weapons or wings based on the blueprints your faction knows.

For a quick test with Console Commands, open a test colony's market and run `addindustry fpa_orbitalstation` if the colony has no orbital station. Start each upgrade normally and run `fastbuild` to finish construction. This command also completes other active construction at that colony.

## Ships

| Ship | Role | DP | OP | Ship system |
| --- | --- | ---: | ---: | --- |
| Relay | Priority courier | 2 | 26 | Maneuvering Jets |
| Caliper | Survey frigate | 5 | 40 | Survey Burst |
| Capstan | Salvage tug | 6 | 42 | Maneuvering Jets |
| Dewpoint | Cryogenic fuel tanker | 4 | 38 | Flare Launcher |
| Causeway | Modular freighter | 6 | 55 | Flare Launcher |
| Hearth | Personnel transport | 9 | 52 | Active Flare Launcher |
| Shear | Assault destroyer | 9 | 80 | Plasma Burn |
| Pavise | Escort destroyer | 10 | 85 | Accelerated Ammo Feeder |
| Cradle | Fleet repair tender | 11 | 65 | Maintenance Field |
| Quarrel | Artillery destroyer | 11 | 95 | High Energy Focus |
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
| Polaris | Survey battleship | 64 | 305 | Survey Burst |
| Horizon | Heavy survey battleship | 72 | 335 | Maintenance Field |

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

## Ship and wing availability

Independents and Tri-Tachyon have access to the ships and wings. The Expedition Systems Package unlocks all 16 subcapital ships and both wings. The Capital Systems Package unlocks Breakwater, Rampart, Horizon, Polaris, Foundry, Headwater, and Portage.

## Installation and saves

Download [Farpoint_Aerospace_1.1.0.zip](https://github.com/GaiusCassiusL/Starsector_Farpoint-Aerospace/releases/download/v1.1.0/Farpoint_Aerospace_1.1.0.zip). Close Starsector and move any older Farpoint folder out of `Starsector/mods/`. Extract the ZIP into `Starsector/mods/`. Check that the manifest is at `Starsector/mods/Farpoint_Aerospace_1.1.0/mod_info.json`, then enable Farpoint Aerospace 1.1.0 in the launcher.

If you download the source from GitHub, place the folder containing `mod_info.json` directly inside `Starsector/mods/`. The Java sources load in the game without a separate build step.

Start a new campaign for this build. Older saves can reference removed ships, weapons, and scripts. Keep the previous build with any campaigns that depend on it.

### Updates with TriOS

If your copy lacks `farpoint_aerospace.version`, install this build once using the steps above. TriOS can then check for newer versions and download them from the repository’s `main` branch, including release candidates.

See [technical notes](docs/CURRENT_TECHNICAL_STATUS.md) for loadouts and validation.
