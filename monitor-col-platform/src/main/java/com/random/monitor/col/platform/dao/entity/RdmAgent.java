package com.random.monitor.col.platform.dao.entity;


import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;

@Data

public class RdmAgent implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @TableId(type = IdType.AUTO)

    /**
     * agent_id
     */
    private String agentId;

    /**
     * tenant_id
     */
    private String tenantId;

    /**
     * host_name
     */
    private String hostName;

    /**
     * ip
     */
    private String ip;

    /**
     * version
     */
    private String version;

    /**
     * apps
     */
    private String apps;

    /**
     * tags
     */
    private String tags;

    /**
     * modified_time
     */
    private Date modifiedTime;

    /**
     * online_status
     */
    private String onlineStatus;

    public RdmAgent() {}
}