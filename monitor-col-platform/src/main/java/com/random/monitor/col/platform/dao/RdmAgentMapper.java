package com.random.monitor.col.platform.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.random.monitor.col.platform.dao.entity.RdmAgent;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface RdmAgentMapper extends BaseMapper<RdmAgent> {

    @Select(
            "<script>select t0.* from rdm_agent t0 " +
                    //add here if need left join
                    "where 1=1" +
                    "<when test='agentId!=null and agentId!=&apos;&apos; '> and t0.agent_id=#{agentId}</when> " +
                    "<when test='tenantId!=null and tenantId!=&apos;&apos; '> and t0.tenant_id=#{tenantId}</when> " +
                    "<when test='hostName!=null and hostName!=&apos;&apos; '> and t0.host_name=#{hostName}</when> " +
                    "<when test='ip!=null and ip!=&apos;&apos; '> and t0.ip=#{ip}</when> " +
                    "<when test='version!=null and version!=&apos;&apos; '> and t0.version=#{version}</when> " +
                    "<when test='apps!=null and apps!=&apos;&apos; '> and t0.apps=#{apps}</when> " +
                    "<when test='tags!=null and tags!=&apos;&apos; '> and t0.tags=#{tags}</when> " +
                    "<when test='modifiedTime!=null and modifiedTime!=&apos;&apos; '> and t0.modified_time=#{modifiedTime}</when> " +
                    "<when test='onlineStatus!=null and onlineStatus!=&apos;&apos; '> and t0.online_status=#{onlineStatus}</when> " +
                    //add here if need page limit
                    //" limit ${page},${limit} " +
                    " </script>")
    List<RdmAgent> pageAll(RdmAgent queryParamDTO, int page, int limit);

    @Select("<script>select count(1) from rdm_agent t0 " +
            //add here if need left join
            "where 1=1" +
            "<when test='agentId!=null and agentId!=&apos;&apos; '> and t0.agent_id=#{agentId}</when> " +
            "<when test='tenantId!=null and tenantId!=&apos;&apos; '> and t0.tenant_id=#{tenantId}</when> " +
            "<when test='hostName!=null and hostName!=&apos;&apos; '> and t0.host_name=#{hostName}</when> " +
            "<when test='ip!=null and ip!=&apos;&apos; '> and t0.ip=#{ip}</when> " +
            "<when test='version!=null and version!=&apos;&apos; '> and t0.version=#{version}</when> " +
            "<when test='apps!=null and apps!=&apos;&apos; '> and t0.apps=#{apps}</when> " +
            "<when test='tags!=null and tags!=&apos;&apos; '> and t0.tags=#{tags}</when> " +
            "<when test='modifiedTime!=null and modifiedTime!=&apos;&apos; '> and t0.modified_time=#{modifiedTime}</when> " +
            "<when test='onlineStatus!=null and onlineStatus!=&apos;&apos; '> and t0.online_status=#{onlineStatus}</when> " +
            " </script>")
    int countAll(RdmAgent queryParamDTO);

}