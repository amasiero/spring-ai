To set a specific Java version for one directory using SDKMAN, you can use the `.sdkmanrc` file feature:

1. **Navigate to your directory** and create a `.sdkmanrc` file:
   ```bash
   cd /path/to/your/project
   sdk env init
   ```

2. **Edit `.sdkmanrc`** to specify your desired Java version:
   ```
   java=25.0.1-zulu
   ```

3. **Activate it automatically** - SDKMAN will auto-switch when you `cd` into the directory if you have this in your shell config:
   ```bash
   sdk env
   ```

   Or enable auto-env in `~/.sdkman/etc/config`:
   ```
   sdkman_auto_env=true
   ```

**Quick example for your spring-ai directory:**
- `sdk list java` - see available versions
- `sdk install java 25.0.1-zulu` - install if needed
- `sdk env init` - creates `.sdkmanrc`
- Edit `.sdkmanrc` with your version
- `sdk env` - applies settings for current shell session

This keeps your project-specific Java version isolated without affecting your global SDKMAN installation.