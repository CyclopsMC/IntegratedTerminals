# Changelog for Minecraft 26.1.2
All notable changes to this project will be documented in this file.

<a name="26.1.2-1.11.5"></a>
## [26.1.2-1.11.5](https://github.com/CyclopsMC/IntegratedTerminals/compare/26.1.2-1.11.4...26.1.2-1.11.5) - 2026-12-21 12:49:27


### Fixed
* Fix storage terminal overflowing quantity past the long range (#253)
* Only load Integrated Crafting game tests when it is present (#250)

<a name="26.1.2-1.11.4"></a>
## [26.1.2-1.11.4](https://github.com/CyclopsMC/IntegratedTerminals/compare/26.1.2-1.11.3...26.1.2-1.11.4) - 2026-12-13 14:39:30 +0100


### Fixed
* Fix crafting job plan crash when a running job finishes (#246)
* Fix crash when a crafting job finishes with its plan open (#245)

<a name="26.1.2-1.11.3"></a>
## [26.1.2-1.11.3](https://github.com/CyclopsMC/IntegratedTerminals/compare/26.1.2-1.11.2...26.1.2-1.11.3) - 2026-11-21 14:05:11 +0100


### Fixed
* Fix crash when a scrolled crafting job plan with collapsed rows refreshes (#243), Closes #242

<a name="26.1.2-1.11.2"></a>
## [26.1.2-1.11.2](https://github.com/CyclopsMC/IntegratedTerminals/compare/26.1.2-1.11.1...26.1.2-1.11.2) - 2026-11-15 11:09:17 +0100


### Added
* Add translations through Crowdin (#239)

### Fixed
* Validate distance and part type for terminal packets with part positions (#241), Closes GHSA-hg9c-74wg-w4gg

<a name="26.1.2-1.11.1"></a>
## [26.1.2-1.11.1](https://github.com/CyclopsMC/IntegratedTerminals/compare/26.1.2-1.11.0...26.1.2-1.11.1) - 2026-10-17 10:17:14 +0200


### Fixed
* Fix widgets piling up in the crafting job terminal (#238)

<a name="26.1.2-1.11.0"></a>
## [26.1.2-1.11.0](https://github.com/CyclopsMC/IntegratedTerminals/compare/26.1.2-1.10.0...26.1.2-1.11.0) - 2026-10-17 09:12:40 +0200


### Added
* Add interactive graph-based view for crafting plans (#233)

A graph is shown in the crafting plan preview and in the plan of running
jobs, next to the existing tree list and compact views, and replaces the tree
list as the default tree-based view. It supports zooming, fitting the plan
to the view, collapsing nodes, fullscreen mode, and supports live updates.

### Fixed
* Show the ingredients taken from storage in crafting plan previews (#234)
* Fix missing ingredients of running jobs being multiplied (#235)

<a name="26.1.2-1.10.0"></a>
## [26.1.2-1.10.0](https://github.com/CyclopsMC/IntegratedTerminals/compare/26.1.2-1.9.1...26.1.2-1.10.0) - 2026-09-12 09:50:13 +0200


### Added
* Fill the crafting grid once JEI auto-crafted ingredients are done (#18)
* Show crafting jobs that are blocked by a full storage network (#224)
* Show the crafting machine in crafting option tooltips (#216), Closes #181
* Show the channels of ingredients in storage terminal tooltips (#218), Closes #71

### Changed
* Avoid Storage Terminal interaction lag when on slow servers (#217)
  The storage terminal now shows interactions before the server confirms them.
* Reuse the crafting job toast from IntegratedTerminals (#17)
* Emit a crafting handler-agnostic event when a crafting job completes (#225)
  Required for CyclopsMC/IntegratedCrafting#142
* Alias the wildcard ingredients view when there is only one channel (#223)
  This improves client performance.
* Make JEI toast style consistent with the rest

### Fixed
* Fix JEI slot highlights being drawn over the transfer tooltip (#19)

<a name="26.1.2-1.9.1"></a>
## [26.1.2-1.9.1](https://github.com/CyclopsMC/IntegratedTerminals/compare/26.1.2-1.9.0...26.1.2-1.9.1) - 2026-09-06 13:30:24 +0200


### Changed
* Make JEI toast style consistent with the rest

### Fixed
* Fix dedicated servers crashing on the crafting job toast packet (#220)

<a name="26.1.2-1.9.0"></a>
## [26.1.2-1.9.0](https://github.com/CyclopsMC/IntegratedTerminals/compare/26.1.2-1.8.0...26.1.2-1.9.0) - 2026-09-05 19:05:05 +0200


### Added
* Show a toast when a requested crafting job is completed (#214), Closes CyclopsMC/IntegratedCrafting#175
* Add ender-upgradable storage terminals with an ender chest tab (#213), Closes #177
* Show crafting plan progress and duration estimations (#211), Closes #145
* Allow ordering craftable ingredients first or last in the storage terminal (#212), Closes #128
* Show a hint in the storage terminal when no tab is selected (#215)
* Show icons for crafting requirements (#210), Closes #206
* Show a spinner overlay on ingredients that are being crafted (#209), Closes #138

<a name="26.1.2-1.8.0"></a>
## [26.1.2-1.8.0](https://github.com/CyclopsMC/IntegratedTerminals/compare/26.1.2-1.7.1...26.1.2-1.8.0) - 2026-08-24 20:12:29 +0200


### Changed
* Pause sorting in the storage terminal while shift is held (#207), Closes #154
* Allow going back from the crafting plan gui to the amount gui (#208), Closes CyclopsMC/IntegratedCrafting#140
* Mark craftingPlannerEnableMultithreading as unsafe, Closes CyclopsMC/IntegratedCrafting#211

<a name="26.1.2-1.7.1"></a>
## [26.1.2-1.7.1](https://github.com/CyclopsMC/IntegratedTerminals/compare/26.1.2-1.7.0...26.1.2-1.7.1) - 2026-07-29 14:24:16 +0200


### Added
* Add translations through Crowdin

### Changed
* Restore REI compat

<a name="26.1.2-1.7.0"></a>
## [26.1.2-1.7.0](https://github.com/CyclopsMC/IntegratedTerminals/compare/26.1.2-1.6.31...26.1.2-1.7.0) - 2026-06-20 13:41:43 +0200


### Added
* Add translations through Crowdin (#202)
* Notify user when auto-craft started from JEI with toast
  Closes CyclopsMC/IntegratedCrafting#203
* Group crafting jobs for identical items when auto-crafting through JEI

<a name="26.1.2-1.6.31"></a>
## [26.1.2-1.6.31] - 2026-04-25 07:40:57 +0200


Initial 26.1.2 release
