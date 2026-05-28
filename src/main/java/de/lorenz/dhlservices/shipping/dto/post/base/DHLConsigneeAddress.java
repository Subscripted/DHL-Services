package de.lorenz.dhlservices.shipping.dto.post.base;

public sealed interface DHLConsigneeAddress permits
        DHLConsignee,
        DHLConsigneeLocker,
        DHLConsigneePoBox,
        DHLConsigneeRetail {

    String name1();
    String name2();
    String name3();
    String postalCode();
    String city();
    String country();
    String countryCode();
    String contactName();
    String phone();
    String email();
}