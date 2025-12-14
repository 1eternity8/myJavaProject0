package com.javaPro.myProject.modules.product.entity;

import lombok.Data;

import java.util.Date;
import java.io.Serializable;
import java.util.List;

/**
 * 音乐专辑表(Product)实体类
 *
 * @author
 * @since  11:27:18
 */
@Data
public class Product implements Serializable {
    private static final long serialVersionUID = -72992493950183581L;

    private Integer id;
    /**
     * 音乐专辑名
     */
    private String productname;
    /**
     * 音乐专辑描述
     */
    private String productdes;
    /**
     * 图片
     */
    private String img;
    /**
     * 认证
     */
    private String chengben;
    /**
     * 价格
     */
    private String kedanjia;
    /**
     * 编码格式
     */
    private String kucun;
    /**
     * 专辑版权方
     */
    private String fahuotianshu;
    /**
     * 艺术家
     */
    private String chandi;
    /**
     * 发行公司
     */
    private String guige;
    /**
     * 商家id
     */
    private Integer companyid;
    /**
     * 创建时间
     */
    private Date createtime;
    /**
     * 状态
     */
    private String status;
    /**
     * 更新时间
     */
    private Date updatetime;
    /**
     * 音乐专辑类型
     */
    private String producttype;
    private String typeName;
    /**
     * 销售量
     */
    private String spare1;
    /**
     * 折扣
     */
    private String spare2;

    private Boolean likeFlag;
    private String userid;
    private String detailimg;
    private List<String> detailImgList;



}

