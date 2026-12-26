# Custom Actions mod for Wurm Unlimited (Client)

Requires [Ago's Client Mod Launcher](https://github.com/ago1024/WurmClientModLauncher/releases) to run.

This mod is free software: you can redistribute it and/or modify it under the terms of the [GNU Lesser General Public License](http://www.gnu.org/licenses/lgpl-3.0.en.html) as published by the Free Software Foundation, either version 3 of the License, or (at your option) any later version.

See the [forum thread](https://forum.wurmonline.com/index.php?/topic/136575-released-improved-compass-no-winter-better-tooltips-custom-actions-max-toolbelt-time-lock-skill-gain-tracker-updated-june-2/) for more details and my other mods.


### Brief instructions
Type "act_show on" in the console. This will let you see action IDs on the right click menu.

![action ids](http://i.imgur.com/aY4voyx.jpg)

Bind your hotkey using 'bind <key> "act <id> hover"'. The double quotes around the action are required. For example bind ctrl+b "act 222 hover" will open the bank window if you hover your mouse over a settlement token and press ctrl+b

![binding](http://i.imgur.com/2WXkmXf.jpg)

### All options

```
bind B "act <id> <target>"
bind B "act <id> <target> | <id> <target>"
bind B "act <id> <target> | <id> <target> | <id> <target>"
```
_Chaining commands will queue actions. You must have high enough ML for the number of actions_

<<<<<<< HEAD
| Target      |                                                                  |
| ----------- | ---------------------------------------------------------------- |
| `hover`     | Uses the specified action upon the hovered item, object or tile  |
| `selected`  | Uses the specified action upon the selected tile/object          |
| `activated` | Uses the specified action upon the currently activated item      |
| `toolbelt`  | Activates the tool in belt slot `<id>`                           |
| `body`      | Uses the specified action upon the characters body               |
| `tile`      | Uses the specified action on current tile                        |
| `tile_{dir}`| Uses the specified action on nearby tile (n,e,w,s,ne,nw,se,sw)   |
| `area`      | Uses the specified action on 3x3 tiles around current tile       |
| `@tb{n}`    | Uses the specified action on item in toolbelt slot #n            |
| `@eq{n}`    | Uses the specified action on item in activated character slot #n |
| `@neaby{n}` | Uses the specified action for items and creatures in radius #n   |
=======
| Target       |                                                                 |
|--------------|-----------------------------------------------------------------|
| `hover`      | Uses the specified action upon the hovered item, object or tile |
| `body`       | Uses the specified action upon the characters body              |
| `tool`       | Uses the specified action upon the currently activated item     |
| `selected`   | Uses the specified action upon the selected tile/object         |
| `tile`       | Uses the specified action on current tile                       |
| `tile_{dir}` | Uses the specified action on nearby tile (n,e,w,s,ne,nw,se,sw)  |
| `area`       | Uses the specified action on 3x3 tiles around current tile      |
| `trees`      | Like `area` but only affects tree and bush tiles                |
| `@tb{n}`     | Uses the specified action on item in toolbelt slot #n           |
| `toolbelt`   | Activates the tool in belt slot `<id>`                          |
>>>>>>> upstream/master

### Examples

| Command                         | Description                                |
| ------------------------------- | ------------------------------------------ |
| `bind space "act 3 toolbelt \| 154 tile \| 4 toolbelt \| 318 tile"` | Activate slot 3 (say, a shovel) and pack the tile you are standing on, after that it will activate slot 4 (say a rake) and cultivate the same tile |
| `bind r "act 163 hand"` | Repair your current tool |
| `bind f "act 183 @tb1"` | Drinks from toolbelt slot #1 (if it contains water) |

---
# Default action extension for mod
#### by [dmvict](https://github.com/dmvict)

The extension aims to improve the game experience by fine-tuning the interaction with the game world using a restricted number of keybindings.

### General information

- the mod is distributed `as is`, any bugfixes and further support are not included
- it's an extension of the original mod, it tries to keep the original behavior and provides additional features that can be used side by side
- known features and limitations are described in this document
- any reasonable changes to code or documentation are welcome

### Breaking changes

The new version of the mod is fully compatible with the previous versions. The exception is the renaming of action `tool` to `activated`. The change makes sense since the actions declared via a rule `act 1 activated` will be applied to any activated item in the user's inventory/backpack/character window.

Other breaking changes are not known at the moment.

### Quick start

There are two ways to begin work with default actions:
- the game is launched
- the game is not launched

#### Quick start with launched game

- open the console (press `F1`) and type `act_default save`. It creates a file with properties for default actions. You can find the file in the directory with the mod file `action.jar`
- navigate to the directory `[your game directory]/mods/action`
- open the file `act_default.properties` in your preferred editor
- put in the example config and save the file
```properties
# 162 - repair
activated.hatchet=162
# 183 - drink
activated.water=183

# 223 - forage
hover.Grass=223
# 145 - mine
hover.Cave\ wall=145
```

- in the game console window type `act_default load`. It will load the changed file and you'll be able to work with default actions
- make a few keybindings to interact with the mod. For example: `bind F "act default hover"` and `bind R "act default activated"`
- open the inventory, activate `hatchet` and then press `R`. It will repair the hatchet. If you activate water in some container and then press the bound key, the character will start drinking
- to try hover actions, find a grass tile that is named `Grass` and press the bound key. The character should start foraging. Please make sure that the tile is named exactly `Grass`, because any other text will break the rule

#### Quick start without launched game

- navigate to the directory `[your game directory]/mods/action` and create the file `act_default.properties`
- open the file `act_default.properties` in your preferred editor
- put in the example config above and save the file
- launch the game
- make a few keybindings to interact with the mod. For example: `bind F "act default hover"` and `bind R "act default activated"`
- open the inventory, activate `hatchet` and then press `R`. It will repair the hatchet. If you activate water in some container and then press the bound key, the character will start drinking
- to try hover actions, find a grass tile that is named `Grass` and press the bound key. The character should start foraging. Please make sure that the tile is named exactly `Grass`, because any other text will break the rule

### Command interface and config file

#### Default action commands

The extension introduces a special command `act_default`. It allows you to make a few actions with the config:
- `act_default save` - saves the current in-memory config into the config file. It is useful if you have updated the config at runtime and want to save it. **Important:** the command rewrites the original file and saves the raw config. It means that if you have comments, they will be removed. The updated config will have alphabetically sorted target sections. Please back up your original config manually if it is required
- `act_default load` - loads the configuration from the config file while the game is launched. It is useful if you've changed some rule while the game is open and want to use it immediately
- `act_default print` - prints the current rules (keys), it is designed for debugging and can be used before saving the updated file

#### How to make keybind

The extension introduces `default` and `alt` (alternative) actions per target.

It's almost the same as the original command, except that instead of the action id you have to put the keyword `default` or `alt`.

Example:
```
bind F "act default hover"
bind Shift+R "act alt activated"
```

**Notice.** Action piping via the `|` symbol is not changed, but at the same time it's not tested.

#### Config file

All target rules are stored in the file `act_default.properties` in the directory of the mod. The file uses the [`.properties` file](https://en.wikipedia.org/wiki/.properties) syntax. This format was chosen to reduce the size of the bundled file `action.jar`.

Each line of the file declares a rule for the performed action. The syntax of the rule is:
```
[target_name].[rule_name]=[default_action_id]|[alternative_action_id]
```
where
- `target_name` - the name of the targeted action. It can be: `hover`, `selected`, `activated`, `toolbelt`, `body`, `tile`, `tile_n`, `tile_ne`, `tile_nw`, `tile_s`, `tile_se`, `tile_sw`, `tile_e`, `tile_w`, `area`, `@tb{n}`, `@eq{n}`, `@neaby{n}`
- `rule_name` - a rule with special syntax. It depends on the target and is described in the topics below. The general rule syntax is described in the next section
- `default_action_id` and `alternative_action_id` - numbers that represent actions in the game. You can see these numbers using the command `act_show on` and then place the correct values. Example: `3|6`. **Note:** you can use the syntax with only `default_action_id` and omit `alternative_action_id`, as in the example in the quick start. It means that the alternative action is `1` - examine object

##### Kinds of rules

All rules are divided into two categories:
- strict rules
- patterns

###### Strict rules

This kind of rules uses the full descriptor of an object. As said above, it depends on the target. In the example for the quick start all rules are strict. It means that each of them describes the full name that is used for a target.

The order of declaration of strict rules does not affect behavior. If an action matches a strict rule, it will perform the action declared in that rule.

###### Patterns

Pattern rules are strings with special symbols and syntax that allow you to apply an action to a variety of game objects. The order of declaration of patterns affects behavior.

The special symbols are:
- `*` - any number of symbols
- `&&` - boolean AND that combines two rules

The special modifier is:
- `@activated` - the pattern after this modifier matches the activated item. The modifier works only in the second rule. Placing it in the first rule doesn't work

The special rules are:
- `default` - apply the default or alternative action to the object if the other rules have no matches
- `default&&@activated[pattern]` - apply the default action to the object if the other rules have no matches. It depends on the activated item

**Examples of patterns**

The provided examples use the target `hover` and mock actions `1|1`.

```properties
# The rule declares that the hovered object can have any beginning but should end with `stump`
# Examples: `oakenwood stump`, `willow stump`, etc.
# Default action is 1 and alternative action is 1
hover.*stump=1|1

# The rule declares that the hovered object can have any ending but should start with `Pile`
# Examples: `Pile of logs`, `Pile of clay`, etc.
# Default action is 1 and alternative action is 1
hover.Pile*=1|1

# The rule declares that the hovered object should contain the word `horse`
# Examples: `Venerable horse, Gray`, `Aged horse, White`, etc.
# Default action is 1 and alternative action is 1
hover.*horse*=1|1

# The rule declares that the hovered object should have a name that starts with `small` and ends with `cart`
# Examples: `small oakenwood cart`, `small willow cart`, etc.
# Default action is 1 and alternative action is 1
hover.small*&&*cart=1|1

# The rule declares that the hovered object should be a dirt tile, and if `shovel` is activated, then the rule will match
# Examples: `Dirt`, `Dirt (flat)`, etc.
# Default action is 1 and alternative action is 1
hover.Dirt*&&@activatedshovel=1|1

# The rule declares that the hovered object should be a horse, and if any sword is activated, then the rule will match
# Examples: `Venerable horse, Gray`, `Aged horse, White`, etc.
# Default action is 1 and alternative action is 1
hover.*horse*&&@activated*sword=1|1

# The rule declares that if the other rules failed and the shovel is activated now, then the action will be performed
# Examples: `Cobblestone`, `Grass`, etc.
# Default action is 1 and alternative action is 1
hover.default&&@activatedshovel=1|1

# The rule declares that the actions will be performed on hovered objects if all other rules fail,
# including defaults with activated items
# Examples: `Cobblestone`, `Grass`, etc.
# Default action is 1 and alternative action is 1
hover.default=1|1
```

##### Summary, features, limitations of config file

- you can write target rules in any order, there is no need to sort them
- the order of declaration of strict rules does not affect behavior
- the order of declaration of patterns affects behavior. The first matched pattern has higher priority, so keep the patterns in the correct order
- the rule `default` has lower priority than the other rules
- the rule `default` has lower priority than `default&&@activated`
- the rule `default` is the only rule that can be the first part of a `&&` pattern
- declaring a strict rule as the first part of a `&&` pattern doesn't work. You have to add `*` in the correct places to make it work
- the config file has only one option, `runtime_update`, that does not relate to target rules. The option allows updating strict rules from matched patterns at runtime. It has the following logic: if `runtime_update=true` and the mod found a match with a pattern that doesn't use the `@activated` modifier, then the list of strict rules will be populated with this match. It allows avoiding repeated searches in patterns. Known limitation is that the runtime update could not work correctly if config contains several similar rules with fallback:
```properties
hover.*horse*&&*Gray=2|2
hover.*horse*=1|1
```
In that case, if `runtime_update` is enabled, the first match will be used for all further action calls
- the performance of pattern matching hasn't been investigated. The suggestion about performance is the following: it is better to use fewer patterns and more strict rules to have a quick response

### Target sections behavior

#### Hover

**Tested.**

The most complex target, because it has non-intuitive things that are dictated by both game logic and implementation.

**Behavior.** Performs an action on the hovered object or on the hovered item in a container window.
- for a hovered object, the full hovered name is used to check against patterns. It's important because hovered names can have very different structure and contain special symbols. Some external mods can change hovered names
- for hovered items in a container window, the mod matches the name of the activated item. The reason for that is in the game logic: a hovered item in a container does not produce a hovered name

**Motivation.** In the real world, when we're looking at some object, we know the actions that we can do with that object and we have some preferred actions. It is important that if we have some tool (object) in our hands, we also know how to apply the tool to the object.

**Examples.**
```properties
# if we hover any grass tile, we prefer to forage it, the alternative is botanizing
hover.Grass*=223|224
# we can hover a pelt object on the floor and then the character will try to improve it
# but the real usage is the following:
# if a pelt is activated, then try to improve the hovered item in some opened window, the alternative is repairing
hover.*pelt*=192|162
```

#### Activated

**Tested.**

Applies an action to the activated item in your inventory/backpack/character window.

**Behavior.** The action matches only the base name of the activated item. It does not use the description after the comma symbol. For example, if you have an iron and a steel item in your inventory, then the action will be the same.

Since it works with the activated item, there is no sense in using the pattern `&&@activated`.

**Motivation.** If we prepare some item, then we know what we prefer to do with it.

**Examples.**
```properties
# if we activate water, then we prefer to drink it, alternatively pour it on the ground
activated.water=183|7
# if any sword is activated, then we prefer to repair it (in most cases it will be in the character window)
# alternatively we equip it (inventory)
activated.*sword=162|582
```

#### Selected

Applies an action to the selected item in the game world. It doesn't work with a selected item in some container.

**Tested.**

**Behavior.** The action matches the full name of the selected item. It's important because selected names can have very different structure and contain special symbols. Some external mods can change selected names.

**Motivation.** If we select some item, then we know what we prefer to do with it and how to apply a tool to it.

**Examples.**
```properties
# if we select some bush, then we prefer to pick a sprout, alternatively cut it down
selected.*bush*=187|96
```

#### Toolbelt

**Tested.**

Selects a tool in the toolbelt according to the hovered object.

**Behavior.** The action matches the full name of the hovered item and selects a tool from the toolbelt. As described in the hover target, there is a possible situation where you hover some window and there is no hovered object. In that case the selected item is used for determining the required tool. Be careful with names. The available range of values is 1-10 (the number of toolbelt slots depends on the quality of the toolbelt).

**Motivation.** When we see an object, then we know what tool we can use for it.

**Examples.**
```properties
# let's suppose that tool #1 is a hatchet and tool #2 is a sickle. Then if we hover a tree,
# by default we get the hatchet, otherwise the sickle
toolbelt.*tree*=1|2
```

#### Body

Applies an action to a body item.

**Not tested, because no way to test it was found.**

**Behavior.** Matches the body item name as in the original mod and applies the action.

**Motivation.** The motivation is the same. We're applying the correct action to a body item.

**Examples.**

Not available.

#### @Tb, @Eq, @Nearby

Applies an action to the toolbelt item in some slot (@tb), the equipped item in some slot (@eq) or to objects in a radius determined by a number (@nearby).

**Partially tested.**

**Behavior.** The only available keys are `default` and `default&&@activated`.

**Motivation.** Since the target determines only slots/radius, we have only default actions available for it. To vary the behavior we can use the `&&@activated` pattern.

**Examples.**

```properties
# repair the tool in slot #1 by default, otherwise examine it
@tb1.default=162|1

# repair the character window item in slot #1 by default, otherwise examine it
@eq1.default=162|1

# cut down objects in radius 2m if a hatchet is activated, otherwise examine them
@neaby2.default&&@activatedhatchet=96|1
```

#### Area, tile, tile_n, tile_ne, tile_nw, tile_s, tile_se, tile_sw, tile_e, tile_w

Applies an action to the area around (9 tiles) or to the selected tile.

**Not tested.**

**Behavior.** The only available keys are `default` and `default&&@activated`.

**Motivation.** The game provides no known way to determine the tile on which the character is standing, and we cannot depend on hover behavior because it has more variations. To vary the behavior we can use the `&&@activated` pattern.

**Examples.**

```properties
# cut down all things around, otherwise examine them
area.default=96|1

# pick a sprout on the current tile if a sickle is activated, alternatively prune it
tile.default&&@activatedsickle=187|373

# pick a sprout on the tile to the north of the character if a sickle is activated,
# alternatively prune it
tile_n.default&&@activated=187|373
```

### Examples of usage

Take into account that the examples will work when the option `runtime_update=false` (default value).

#### Switching of tools by single keybind

To have such behavior we can set up two rules: a fallback and one matching the activated tool.

The example works with a toolbelt with two slots.
```properties
# we activate the sickle when we're hovering a tree and the hatchet is already activated
toolbelt.*tree*&&@activatedhatchet=2|1
# we activate the hatchet in slot #1 when hovering some tree
# in any case except when the tool is already activated
toolbelt.*tree*=1|2
```

#### Perform correct action depending on activated item

To have such behavior we can set up many rules, but it should have at least one rule.

```properties
# single action (digging) that will be performed only if a shovel is activated
hover.Tar*&&activatedshovel=144|1

# cut down the tree if it is selected and a hatchet is activated
selected.*tree*&&@activatedhatchet=96|1
# pick a sprout from the tree if it is selected and a sickle is activated, alternatively prune it
selected.*tree*&&@activatedsickle=187|373
# in any other case forage or botanize this tile
selected.*tree*=223|224
```

#### Combination of selected item and hovered object in window

Above we described the case where the activated item is used for improving/repairing some item in a window. It's a good example. The other important usage of this behavior is healing, because the character window allows you to heal wounds by hovering them. The healing item should be activated.

```properties
# make first aid with cotton if a wound is hovered and cotton is activated
hover.cotton=196|1
# treat with healing cover if a wound is hovered and healing cover is activated
hover.healing\ cover=284|1
```
#### Drinking from container

In the case described above you have to activate water to drink. Some containers allow you to drink from them, so it is better to use them instead of the water itself. There are possibly other examples where a container is preferable to the items inside, but the author doesn't know them.

```properties
# if a water skin is activated, drink from it, alternatively repair it
activated.water\ skin=183|162
```
