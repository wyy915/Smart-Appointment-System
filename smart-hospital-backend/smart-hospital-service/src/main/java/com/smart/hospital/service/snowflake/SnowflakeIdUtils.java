package com.smart.hospital.service.snowflake;

import com.smart.hospital.service.snowflake.config.SnowflakeIdWorker;

/**
 * @author: 薯条哥搞offer
 * @date: 2024-04-15
 * @desc:
 */
public class SnowflakeIdUtils {
    private static SnowflakeIdWorker snowflakeIdWorker;

    public SnowflakeIdUtils() {
    }

    public static long nextId() {
        return snowflakeIdWorker.nextId();
    }

    public static void setSnowflakeIdWorker(SnowflakeIdWorker snowflakeIdWorker) {
        SnowflakeIdUtils.snowflakeIdWorker = snowflakeIdWorker;
    }
}
