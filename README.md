# Sleep OP Rewards Minecraft Plugin

Sleep OP Rewards is a Minecraft plugin that rewards players with powerful items when they successfully enter a bed, including enchanted netherite armor, enchanted golden apples, totems of undying, golden apples, an enchanted book, and obsidian.

## Install

1. Install Java 21.
2. Use a Paper Minecraft server compatible with Minecraft 1.21.1 or later, matching the included Paper API target.
3. Build the plugin with Maven:

   ```text
   mvn package
   ```

4. Copy `target/plugin.jar` to your server's `plugins` folder.
5. Start or restart the server.
6. Confirm that `SleepOPItems` loads successfully in the server console.

## Use

1. Join the server.
2. Place and use a bed during a valid sleep period.
3. When the player successfully enters the bed, the plugin adds these rewards to the player's inventory:
   - Netherite chestplate with Protection IV
   - Netherite leggings with Protection IV
   - Netherite boots with Protection IV
   - One enchanted golden apple
   - One totem of undying
   - One golden apple
   - One enchanted book with Sharpness V
   - 64 obsidian

Keep sufficient inventory space available so the rewards can be added successfully.

---

More Minecraft plugin projects by EnderDevelopment: https://github.com/EnderDevelopment

Project page: https://dash.enderdevelopment.com/community/755e48ab-5a9d-4bf9-93c0-70c0181591bf?utm_source=github&utm_medium=readme&utm_campaign=auto_publish&utm_content=755e48ab-5a9d-4bf9-93c0-70c0181591bf
