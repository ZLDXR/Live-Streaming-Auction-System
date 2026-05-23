package com.auction.livestream.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@TableName("auction_goods")
public class AuctionGoods {
    @TableId(type = IdType.AUTO)
    private Long id;
    private String name;
    private String image;
    private String description;
    private BigDecimal startPrice;
    private BigDecimal bidIncrement;
    private BigDecimal maxPrice;
    private Integer totalDuration;
    private Integer delayMin;
    private Integer delayMax;
    private Integer status;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private Long hostId;
    private LocalDateTime createTime;
}
