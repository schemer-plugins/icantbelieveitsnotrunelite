package be.moens.schemer.icantbelieveitsnotrunelite;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Getter
public enum InputType {
  NONE(0),
  PRIVATE_MESSAGE(6),
  SEARCH(11);

  private final int type;
}
