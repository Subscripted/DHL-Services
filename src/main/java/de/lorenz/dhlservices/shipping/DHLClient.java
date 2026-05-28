package de.lorenz.dhlservices.shipping;

import de.lorenz.dhlservices.shipping.dto.post.ShippingOrder;
import de.lorenz.dhlservices.shipping.dto.post.base.*;
import lombok.AccessLevel;
import lombok.SneakyThrows;
import lombok.experimental.FieldDefaults;

import java.net.URI;
import java.net.URISyntaxException;
import java.util.InvalidPropertiesFormatException;
import java.util.List;


@FieldDefaults(level = AccessLevel.PRIVATE)
public class DHLClient {

    final URI shippingURL = new URI("");

    public DHLClient() throws URISyntaxException {

    }
}
