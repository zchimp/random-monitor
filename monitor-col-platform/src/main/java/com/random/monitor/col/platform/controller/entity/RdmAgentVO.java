package com.random.monitor.col.platform.controller.entity;

import lombok.Data;

import java.util.Date;
import java.util.List;

@Data
public class RdmAgentVO {
    /**
     * agent_id
     */
    private String agentId;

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
    private List<String> apps;

    /**
     * tags
     */
    private List<String> tags;

    /**
     * modified_time
     */
    private Date modifiedTime;

    /**
     * online_status
     */
    private String onlineStatus;

    /**
     * scripts
     */
    private List<String> scripts;
}
