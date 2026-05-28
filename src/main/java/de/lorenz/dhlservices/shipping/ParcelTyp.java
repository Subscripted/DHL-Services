package de.lorenz.dhlservices.shipping;


import lombok.AccessLevel;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;

@Getter
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public enum ParcelTyp {

    PAKET("V01PAK"),
    PAKET_INTERNATIONAL("V53WPAK"),
    PAKET_EU("V54EPAK"),
    KLEINPAKET("V62KP"),
    WARENPOST_INTERNATIONAL("V66WPI");

    String identifier;
}
