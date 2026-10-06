package com.example.springboot.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 失物招领
 */
@Data
@AllArgsConstructor
@NoArgsConstructor

@TableName(value = "lost_found")
public class LostFound {

    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;
    @TableField("item_name")
    private String itemName;
    @TableField("type")
    private String type;
    @TableField("description")
    private String description;
    @TableField("location")
    private String location;
    @TableField("username")
    private String username;
    @TableField("real_name")
    private String realName;
    @TableField("phone")
    private String phone;
    @TableField("status")
    private String status;
    @TableField("create_time")
    private String createTime;
}
