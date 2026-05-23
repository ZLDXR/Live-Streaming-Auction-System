package com.auction.livestream.util;

public class Constants {
    public static final Integer AUCTION_STATUS_NOT_STARTED = 0;
    public static final Integer AUCTION_STATUS_ONGOING = 1;
    public static final Integer AUCTION_STATUS_FINISHED = 2;
    public static final Integer AUCTION_STATUS_CANCELLED = 3;

    public static final String REDIS_KEY_AUCTION_CURRENT_PRICE = "auction:current_price:";
    public static final String REDIS_KEY_AUCTION_LOCK = "auction:lock:";
    public static final String REDIS_KEY_AUCTION_ROOM_PREFIX = "auction:room:";
    public static final String REDIS_KEY_BID_IDEMPOTENT = "auction:bid:idempotent:";
}
