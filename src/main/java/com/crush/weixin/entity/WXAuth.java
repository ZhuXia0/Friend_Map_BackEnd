package com.crush.weixin.entity;

import lombok.Data;
import lombok.experimental.Accessors;

/**
 * @Author: ywk
 * @Date: 2025-3-6
 * version 1.0
 */
@Data
@Accessors(chain = true)
public class WXAuth {

    private String encryptedData;
    private String iv;
    private String sessionId;
}
