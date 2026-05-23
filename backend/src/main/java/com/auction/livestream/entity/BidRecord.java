package com.auction.livestream.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@TableName("bid_record")
public class BidRecord {
    @TableId(type = IdType.AUTO)
    private Long id;
    private Long auctionGoodsId;
    private Long userId;
    private BigDecimal bidPrice;
    private LocalDateTime bidTime;
}
