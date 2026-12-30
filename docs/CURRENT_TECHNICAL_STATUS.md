# Farpoint Aerospace technical notes

The mobile roster has eighteen ships with three fits each, plus two fighter variants. Redoubt adds three station cores and fifteen attached modules across its three tiers. Each fit uses vanilla weapons and fills every weapon slot. The PNGs contain no mounted weapons. The game reads slot coordinates from the hull files and assignments from the variants.

## Redoubt station chain

| Industry ID | Station variant | Assembled canvas | Main battery on each of three platforms |
| --- | --- | ---: | --- |
| `fpa_orbitalstation` | `fpa_redoubt_1_Standard` | 576 × 576 | High Intensity Laser and Autopulse Laser |
| `fpa_battlestation` | `fpa_redoubt_2_Standard` | 736 × 736 | Tachyon Lance and Autopulse Laser |
| `fpa_starfortress` | `fpa_redoubt_3_Standard` | 896 × 896 | Tachyon Lance, High Intensity Laser and Autopulse Laser |

The three entries in `data/campaign/industries.csv` use the vanilla OrbitalStation plugin. The orbital station is a sub-item of the existing station category. Upgrade and downgrade links connect each adjacent pair. These structures use the usual station slot and require a functional spaceport. They are excluded from the mobile fleet lists and blueprint packages.

Each core rotates and shares flux dissipation using vanilla hullmods. Vast Bulk protects the core. All attached modules can be destroyed individually and detach on destruction. Each battery faces outward with its own front shield. The assembled art comes from the full-resolution Redoubt sprites. Each module's local coordinates use its own center and its parent slot angle.

Tier II adds 12 point-defense lasers and three single-bay galleries carrying two Swift wings and one Petrel wing in total. Tier III has 21 point-defense lasers, three double-bay galleries with one wing of each type per gallery, and the vanilla high-tech station drone launcher. Each bay has four launch positions. Hangar modules use Fighter Chassis Storage and Recall Device.

## Mobile hulls

| Hull | Sprite in pixels | Weapon slots | Engines |
| --- | ---: | --- | ---: |
| Swift | 32 × 32 | 2 hidden small energy | 2 |
| Petrel | 42 × 36 | 1 hidden small missile | 2 |
| Relay | 48 × 126 | 1 small hybrid | 2 |
| Caliper | 62 × 122 | 2 small energy, 1 small synergy | 2 |
| Capstan | 94 × 206 | 2 small hybrid, 2 small energy | 2 |
| Dewpoint | 62 × 216 | 1 small hybrid, plus 2 flare ports | 2 |
| Causeway | 126 × 274 | 4 small energy, plus 4 separate flare ports | 4 |
| Hearth | 146 × 238 | 2 small hybrid, plus 2 flare ports | 4 |
| Cradle | 214 × 222 | 2 small hybrid, 2 small energy | 4 |
| Osprey | 158 × 262 | 3 medium energy, 2 small energy | 4 |
| Pinion | 140 × 296 | 3 medium energy, 2 small energy | 6 |
| Rift | 146 × 276 | 2 medium energy, 2 small energy hardpoints, 2 small energy turrets | 4 |
| Cobalt | 144 × 278 | 2 medium energy, 4 small energy | 4 |
| Meridian | 202 × 314 | 1 large, 2 medium, 4 small | 4 |
| Asterion | 162 × 284 | 8 medium, 4 small | 4 |
| Foundry | 296 × 348 | 1 medium hybrid, 2 small hybrid, 1 small energy | 5 |
| Headwater | 256 × 536 | 2 medium hybrid, 2 small hybrid, plus 2 flare ports | 5 |
| Portage | 356 × 476 | 2 medium hybrid, 4 small hybrid | 6 |
| Breakwater | 288 × 352 | 3 large, 4 medium, 7 small | 6 |
| Rampart | 322 × 400 | 4 large, 9 small | 5 |

## Light cruiser loadouts

All four cruisers carry Farpoint Expedition Architecture. Each Standard and Expedition fit adds an Integrated Targeting Unit. Expedition also includes Efficiency Overhaul. Each Combat fit carries Hardened Shields.

| Ship | Additional built-in hullmod | Standard main weapons | Expedition main weapons | Combat main weapons |
| --- | --- | --- | --- | --- |
| Osprey | Armored Weapon Mounts | Phase Lance, two Pulse Lasers | Ion Beam, two Graviton Beams | Heavy Blaster, two Phase Lances |
| Pinion | Advanced Turret Gyros | Two Pulse Lasers, Ion Pulser | Ion Beam, Graviton Beam, IR Autolance | Two Phase Lances, Ion Pulser |
| Rift | Insulated Engine Assembly | Two IR Pulse Lasers, two Phase Lances | Two Tactical Lasers, two Graviton Beams | Two Ion Cannons, two Pulse Lasers |
| Cobalt | Advanced Optics | Graviton Beam, Ion Beam, two Tactical Lasers | Graviton Beam, IR Autolance, two Tactical Lasers | Two Phase Lances, two IR Pulse Lasers |

Each fit also has two point-defense lasers. Rift Standard adds Resistant Flux Conduits. Its bow uses two fixed mounts with a 16-degree arc. All other cruiser mounts on these four ships are turrets.

## Logistics loadouts

Each of the nine civilian hulls has one permanent fighter bay except Portage, which has two. Each bay in `ship_data.csv` has its own hidden `LAUNCH_BAY` slot with four launch positions in the hull file. Every preset fits a removable `fpa_swift_wing` for 8 OP in the first bay. Portage fits another Swift wing in the second bay on Standard and Expedition, and a `fpa_petrel_wing` for 13 OP on Combat.

All nine carry Civilian-grade Hull and Farpoint Expedition Architecture. Each Expedition fit includes Efficiency Overhaul. The Combat fits for Relay, Dewpoint, Hearth, Cradle, Foundry, Headwater, and Portage include Militarized Subsystems and retain enough berths for the extra crew.

| Hull | Other built-in hullmods | Standard equipment | Combat equipment |
| --- | --- | --- | --- |
| Relay | Insulated Engine Assembly | LR PD Laser, Expanded Cargo Holds | Vulcan, Hardened Shields |
| Capstan | Salvage Gantry, Drive Field Stabilizer | Two Vulcans, two LR PD Lasers, Efficiency Overhaul | Two Light Dual Machine Guns, two Burst PD Lasers, Armored Weapon Mounts |
| Dewpoint | Solar Shielding | LR PD Laser, Auxiliary Fuel Tanks | Burst PD Laser, Hardened Shields |
| Causeway | None | Four LR PD Lasers, Expanded Cargo Holds | Four Burst PD Lasers, Reinforced Bulkheads |
| Hearth | Reinforced Bulkheads | Two LR PD Lasers, Additional Berthing | Two Vulcans, Hardened Shields |
| Cradle | Automated Repair Unit, Salvage Gantry | Two Vulcans, two LR PD Lasers, Reinforced Bulkheads | Two Light Dual Machine Guns, two Burst PD Lasers, Hardened Shields |
| Foundry | Solar Shielding, Salvage Gantry | Flak Cannon, LR PD Laser, two Vulcans, Expanded Cargo Holds | Dual Flak Cannon, Burst PD Laser, two Light Dual Machine Guns, Reinforced Bulkheads |
| Headwater | Solar Shielding | Two Flak Cannons, two LR PD Lasers, Auxiliary Fuel Tanks | Two Dual Flak Cannons, two Burst PD Lasers, Hardened Shields |
| Portage | Reinforced Bulkheads | Two Flak Cannons, two LR PD Lasers, two Vulcans, Expanded Cargo Holds | Two Dual Flak Cannons, two Light Dual Machine Guns, two Burst PD Lasers, Hardened Shields |

Cradle uses Maintenance Field for combat repairs. Foundry uses the vanilla capital salvage bonus to recover common resources from wreckage. The industrial hatch remains clear of turrets.

Headwater launches fighters forward and fires active flares from the stern shoulders. Its Expedition fit replaces the stern lasers with Vulcans. Portage launches fighters from the two outer hulls, clear of the central pallet. Its Expedition fit uses two PD Lasers forward and two LR PD Lasers aft. Both Expedition fits retain their capacity hullmod.

### Console testing

With Console Commands enabled, use these commands in a test campaign. Replace `_standard` with `_Expedition` or `_Combat` to compare fits.

```text
addship fpa_osprey_standard
addship fpa_pinion_standard
addship fpa_rift_standard
addship fpa_cobalt_standard
addship fpa_relay_standard
addship fpa_capstan_standard
addship fpa_dewpoint_standard
addship fpa_causeway_standard
addship fpa_hearth_standard
addship fpa_cradle_standard
addship fpa_foundry_standard
addship fpa_headwater_standard
addship fpa_portage_standard
```

## Earlier loadouts

The original two ships retain their fits. Meridian uses 135 OP and 30 vents. Breakwater uses 255 OP and 50 vents.

| Variant | Main battery | Secondary weapons | Capacitors |
| --- | --- | --- | ---: |
| Meridian Standard | High Intensity Laser | Hypervelocity Driver, Ion Beam, Harpoon | 27 |
| Meridian Expedition | High Intensity Laser | Hypervelocity Driver, Graviton Beam | 27 |
| Meridian Combat | Autopulse Laser | Heavy Needler, Pulse Laser, Sabot | 23 |
| Breakwater Standard | Tachyon Lance, two Mark IX Autocannons | Flak Cannons, Harpoon pods | 49 |
| Breakwater Expedition | High Intensity Laser, two Gauss Cannons | Flak Cannons, Pilum launchers | 37 |
| Breakwater Combat | Plasma Cannon, two Mark IX Autocannons | Dual Flak Cannons, Sabot pods | 28 |

The remaining small energy mounts on these two ships use Burst PD Lasers or LR PD Lasers. All eighteen Expedition fits use Efficiency Overhaul.

- Caliper trades the Tactical Laser and Harpoons for an Ion Cannon and Sabots on its Combat fit.
- Capstan keeps all four guns on the hull, clear of the salvage arms. Its Combat fit combines Light Dual Machine Guns and Burst PD Lasers.
- Causeway carries Expanded Cargo Holds on Standard and Expedition. Combat uses Reinforced Bulkheads and Burst PD Lasers.
- Asterion pairs Hypervelocity Drivers with Heavy Maulers on Standard and Ion Beams on Expedition. Combat combines Heavy Needlers, Pulse Lasers, Phase Lances, and Sabot pods.
- Rampart carries a Tachyon Lance, High Intensity Laser, and two Gauss Cannons on Standard. Expedition pairs High Intensity Lasers with Mark IX Autocannons. Combat pairs Autopulse Lasers with Storm Needlers.

## Runtime

- All eighteen ships use `fpa_expedition_architecture`. The ship systems and hullmod load their scripts directly.
- Caliper, Meridian, and Cobalt use `fpa_survey_burst`. Breakwater and Cradle use `fpa_maintenance_field`. Overlapping fields apply the strongest bonus for each effect.
- The `fpa_exp_bp` tag covers the thirteen subcapital ships and both wings. The `fpa_capital_bp` tag covers Breakwater, Rampart, Foundry, Headwater, and Portage.
- Swift and Petrel use `fpa_swift_wing` and `fpa_petrel_wing` in `data/hulls/wing_data.csv`. Each costs one carrier bay. The fighter variants use the vanilla `no_weapon_flux` hullmod.
- The mod ID is `farpoint_aerospace` and the release version is `0.21.28`.

## Validation

The station tests reconstructed the sprites from the module PNGs and attachment slots, checked all visible pixels against the approved artwork at combat scale, and checked weapon footprints at rest. All 54 station weapons and nine launch bays were matched to their respective modules. A simulated colony using the installed OrbitalStation class verified the spaceport requirement, variant selection, entity transfer between upgrades, and stability bonuses. These checks do not cover live campaign rendering, combat AI, shield behavior, or fighter recovery.

Static checks covered sprite dimensions, weapon and engine locations, bounds, vanilla weapon and hullmod IDs, slot compatibility, ship OP budgets including wings, bay counts, launch positions, faction lists, fleet roles, and blueprint tags.

All 12 light cruiser fits were checked against the installed vanilla weapon sprites at their resting angles and in the forward firing position. The collision polygons leave the gaps in Osprey's bow and Rift's stern open.

All seven Java sources compiled with the installed JDK and loaded under both bundled Janino versions. Earlier mock combat checks covered danger detection, repair demand, overlapping fields, range, and cleanup.

In-game validation remains pending for refit, wing launch and rearming, battle performance, blueprint acquisition, and campaign fleet generation.
