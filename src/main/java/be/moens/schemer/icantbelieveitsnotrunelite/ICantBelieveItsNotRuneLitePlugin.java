package be.moens.schemer.icantbelieveitsnotrunelite;

import com.google.inject.Inject;
import dev.twilite.cache.definition.BaseVarType;
import dev.twilite.client.eventbus.Subscribe;
import dev.twilite.client.events.KeyEvent;
import dev.twilite.client.plugins.Plugin;
import dev.twilite.client.plugins.PluginDescriptor;
import dev.twilite.client.plugins.scope.PluginScope;
import dev.twilite.client.plugins.scope.PluginScopes;
import dev.twilite.game.Game;
import dev.twilite.game.Interfaces;
import dev.twilite.game.facade.Bank;
import dev.twilite.game.id.InterfaceId;
import dev.twilite.game.id.VarcId;
import lombok.Getter;

@PluginDescriptor(
    name = "I Can't Believe It's Not RuneLite!",
    version = "1.0.1",
    description =
        "Collection of various options available in RuneLite, missing from the native client.",
    tags = {"tette", "runelite", "twilite"},
    config = ICantBelieveItsNotRuneLiteConfig.class,
    enabledByDefault = true)
public class ICantBelieveItsNotRuneLitePlugin extends Plugin {
  @Getter private final ICantBelieveItsNotRuneLiteConfig config;

  @Inject
  public ICantBelieveItsNotRuneLitePlugin(ICantBelieveItsNotRuneLiteConfig config) {
    this.config = config;
  }

  @Override
  public PluginScope scope() {
    return PluginScopes.background();
  }

  @Subscribe
  private void onKeyEvent(KeyEvent event) {
    if (getConfig().isBankSearch()
        && event.pressed()
        && event.controlDown()
        && event.keyCode() == java.awt.event.KeyEvent.VK_F
        && Bank.showing()) {
      // open search box in bank
      event.consume();
      Interfaces.component(InterfaceId.Bankmain.SEARCH)
          .ifPresent(component -> component.interact("Search"));
    } else if (getConfig().isChatDeleteLastWord()
        && event.pressed()
        && event.controlDown()
        && event.keyCode() == java.awt.event.KeyEvent.VK_BACK_SPACE) {
      // delete the last word in the chatbox
      event.consume();
      int inputType = (int) Game.varc(BaseVarType.INTEGER, VarcId.MESLAYERMODE);

      String input =
          inputType == InputType.NONE.getType()
              ? (String) Game.varc(BaseVarType.STRING, VarcId.CHATINPUT)
              : (String) Game.varc(BaseVarType.STRING, VarcId.MESLAYERINPUT);

      if (input == null) {
        return;
      }

      while (input.endsWith(" ")) {
        input = input.substring(0, input.length() - 1);
      }

      int index = input.lastIndexOf(' ') + 1;
      String replacement = input.substring(0, index);

      applyChatText(inputType, replacement);
    }
  }

  private void applyChatText(int inputType, String replacement) {
    if (inputType == InputType.NONE.getType()) {
      Game.setVarc(BaseVarType.STRING, VarcId.CHATINPUT, replacement);
      Game.script(223);
    } else if (inputType == InputType.PRIVATE_MESSAGE.getType()) {
      Game.setVarc(BaseVarType.STRING, VarcId.MESLAYERINPUT, replacement);
      Game.script(222);
    }
  }
}
