package com.eerussianguy.firmalife.common.blockentities;

public enum ClimateType
{
    GREENHOUSE,
    CELLAR,
    ICED_CELLAR_1,
    ICED_CELLAR_2
    ;

    public static final ClimateType[] VALUES = values();

    public static ClimateType byId(int id)
    {
        return id >= VALUES.length ? GREENHOUSE : VALUES[id];
    }
}
