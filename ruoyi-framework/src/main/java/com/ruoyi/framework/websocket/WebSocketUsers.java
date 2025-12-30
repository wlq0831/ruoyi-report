package com.ruoyi.framework.websocket;

import java.io.IOException;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;
import javax.websocket.Session;

import com.alibaba.fastjson2.JSON;
import com.ruoyi.system.domain.SysNotice;
import com.ruoyi.system.service.ISysNoticeService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;

/**
 * websocket 客户端用户集
 * 
 * @author wlq
 */
public class WebSocketUsers
{

    /**
     * WebSocketUsers 日志控制器
     */
    private static final Logger LOGGER = LoggerFactory.getLogger(WebSocketUsers.class);

    /**
     * 用户集
     */
    private static Map<String, Session> USERS = new ConcurrentHashMap<String, Session>();

    private static Map<String, Long> USERIDS = new ConcurrentHashMap<String, Long>();

    /**
     * 存储用户
     *
     * @param key 唯一键
     * @param session 用户信息
     */
    public static void put(String key, Session session)
    {
        USERS.put(key, session);
    }

    public static void putUserId(String key, Long userid)
    {
        USERIDS.put(key, userid);
    }

    /**
     * 移除用户
     *
     * @param session 用户信息
     *
     * @return 移除结果
     */
    public static boolean remove(Session session)
    {
        String key = null;
        boolean flag = USERS.containsValue(session);
        if (flag)
        {
            Set<Map.Entry<String, Session>> entries = USERS.entrySet();
            for (Map.Entry<String, Session> entry : entries)
            {
                Session value = entry.getValue();
                if (value.equals(session))
                {
                    key = entry.getKey();
                    break;
                }
            }
        }
        else
        {
            return true;
        }
        return remove(key);
    }

    /**
     * 移出用户
     *
     * @param key 键
     */
    public static boolean remove(String key)
    {
//        LOGGER.info("\n 正在移出用户 - {}", key);
        Session remove = USERS.remove(key);
        Long userid = USERIDS.remove(key);
        if (remove != null)
        {
            boolean containsValue = USERS.containsValue(remove);
            LOGGER.info("\n 移出结果 - {}", containsValue ? "失败" : "成功");
            return containsValue;
        }
        else
        {
            return true;
        }
    }

    /**
     * 获取在线用户列表
     *
     * @return 返回用户集合
     */
    public static Map<String, Session> getUsers()
    {
        return USERS;
    }

    public static Map<String, Long> getUserIds()
    {
        return USERIDS;
    }

    public static void sendMessage(SysNotice sysNotice)
    {
        Collection<Session> values = USERS.values();
        if(values.size()>0){
            for (Session value : values)
            {
                String msgBody ="";
                Long userid = USERIDS.get(value.getId());
                if(userid!=null){
                    if(sysNotice!=null){
                        msgBody = JSON.toJSONString(sysNotice);
                        sendMessageToUserByText(value, msgBody);
                    }
                }
            }
        }
    }

    /**
     * 群发消息文本消息
     *
     * @param message 消息内容
     */
    public static void sendMessageToUsersByText(String message)
    {
        Collection<Session> values = USERS.values();
        for (Session value : values)
        {
            sendMessageToUserByText(value, message);
        }
    }

    /**
     * 发送文本消息
     *
     * @param session 客户端会话名
     * @param message 消息内容
     */
    public static void sendMessageToUserByText(Session session, String message)
    {
        if (session != null)
        {
            try
            {
                session.getBasicRemote().sendText(message);
            }
            catch (IOException e)
            {
                LOGGER.error("\n[发送消息异常]", e);
            }
        }
        else
        {
            LOGGER.info("\n[你已离线]");
        }
    }

    public static void sendPersonMessage(Long userId,String message)
    {
        Collection<Session> values = USERS.values();
        for (Session value : values)
        {
            Long userid = USERIDS.get(value.getId());
            if(userId == userid){
                sendMessageToUserByText(value, message);
                break;
            }
//            sendMessageToUserByText(value, message);
        }
    }
}
