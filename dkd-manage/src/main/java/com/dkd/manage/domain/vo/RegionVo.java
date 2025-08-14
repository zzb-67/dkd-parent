package com.dkd.manage.domain.vo;

import com.dkd.manage.domain.Region;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

@Data
public class RegionVo extends Region {
    private Integer nodeCount;
}
