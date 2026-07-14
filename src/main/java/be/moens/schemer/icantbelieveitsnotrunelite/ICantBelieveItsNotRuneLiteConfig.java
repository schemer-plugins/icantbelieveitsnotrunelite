package be.moens.schemer.icantbelieveitsnotrunelite;

import dev.twilite.client.config.Config;
import dev.twilite.client.config.annotation.component.CheckBox;
import lombok.Getter;

@Getter
public class ICantBelieveItsNotRuneLiteConfig extends Config {
  @CheckBox(
      key = "bankSearch",
      label = "Bank search hotkey",
      tooltip = "Enable CTRL-F hotkey for opening search in the bank.")
  private boolean bankSearch = true;

  @CheckBox(
      key = "chatDeleteLastWord",
      label = "Chat delete last word hotkey",
      tooltip = "Enable CTRL-Backspace hotkey for deleting the last word in the chat.")
  private boolean chatDeleteLastWord = true;
}
