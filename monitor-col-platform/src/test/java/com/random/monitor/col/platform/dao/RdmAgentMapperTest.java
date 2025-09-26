package com.random.monitor.col.platform.dao;

import com.random.monitor.col.platform.dao.entity.RdmAgent;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Date;

@SpringBootTest
public class RdmAgentMapperTest {
    private static final String AGENT_ID = "550e8400e29b41d4a716446655440000";

    
    private static final String TENANT_ID = "3b9a7c8d1e2f4567890abcdef1234567";

    @Autowired
    RdmAgentMapper rdmAgentMapper;


    @Test
    public void ZBeforeCheck() {
        RdmAgent rdmAgent = rdmAgentMapper.selectById(AGENT_ID);
        if (rdmAgent != null) {
            int i = rdmAgentMapper.deleteById(AGENT_ID);
            System.out.println("before test delete: " + AGENT_ID);
        } else {
            System.out.println("nothing to do, start RdmAgentMapperTest");
        }
    }

    @Test
    public void testInsertRdmAgent() {
        RdmAgent entity = new RdmAgent();

        entity.setAgentId(AGENT_ID);
        entity.setIp("172.22.12.11");
        entity.setHostName("单元测试Agent");
        entity.setVersion("1.0.0");
        entity.setOnlineStatus("online");
        entity.setApps("mysql,tomcat");
        entity.setTags("agent:local,test:random,app:mysql");
        entity.setTenantId(TENANT_ID);
        entity.setModifiedTime(new Date());

        System.out.println("testInsertRdmAgent: " + entity.toString());

        int insert = rdmAgentMapper.insert(entity);
        System.out.println(insert);
    }

    @Test
    public void testUpdateRdmAgent() {
        RdmAgent entity = new RdmAgent();

        entity.setAgentId(AGENT_ID);
        entity.setIp("172.22.12.11");
        entity.setHostName("单元测试Agent");
        entity.setVersion("1.0.0");
        entity.setOnlineStatus("offline");
        entity.setApps("mysql,tomcat");
        entity.setTags("agent:local,test:random,app:mysql");
        entity.setTenantId(TENANT_ID);
        entity.setModifiedTime(new Date());

        System.out.println("testUpdateRdmAgent: " + entity.toString());

        rdmAgentMapper.updateById(entity);

        RdmAgent rdmAgent = rdmAgentMapper.selectById(AGENT_ID);

    }

    @Test
    public void testDeleteRdmAgent() {
        RdmAgent entity = new RdmAgent();

        entity.setAgentId(AGENT_ID);
        entity.setIp("172.22.12.11");
        entity.setHostName("单元测试Agent");
        entity.setVersion("1.0.0");
        entity.setOnlineStatus("online");
        entity.setApps("mysql,tomcat");
        entity.setTags("agent:local,test:random,app:mysql");
        entity.setTenantId(TENANT_ID);
        entity.setModifiedTime(new Date());

        System.out.println("testDeleteRdmAgent: " + entity.toString());

        rdmAgentMapper.deleteById(entity);
    }


}
