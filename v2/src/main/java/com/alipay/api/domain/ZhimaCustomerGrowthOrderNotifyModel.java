package com.alipay.api.domain;

import java.util.Date;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 外部商户订单完成通知
 *
 * @author auto create
 * @since 1.0, 2026-11-13 14:38:02
 */
public class ZhimaCustomerGrowthOrderNotifyModel extends AlipayObject {

	private static final long serialVersionUID = 2537188266888719213L;

	/**
	 * 本次获准访问的外部商户任务ID。
	 */
	@ApiField("behavior_id")
	private String behaviorId;

	/**
	 * 支付成功时间，格式yyyy-MM-dd HH:mm:ss；保持现有调用方与后端解析协议。
	 */
	@ApiField("biz_time")
	private Date bizTime;

	/**
	 * 外部商户用户对应的淘宝用户ID，服务端校验绑定关系。
	 */
	@ApiField("havana_user_id")
	private String havanaUserId;

	/**
	 * 订单唯一号，用于幂等；重试保持不变。
	 */
	@ApiField("out_biz_no")
	private String outBizNo;

	/**
	 * 人民币分，非负整数。
	 */
	@ApiField("pay_amount")
	private Long payAmount;

	/**
	 * 必须属于该调用方与任务获准的业务场景白名单。
	 */
	@ApiField("scene_code")
	private String sceneCode;

	public String getBehaviorId() {
		return this.behaviorId;
	}
	public void setBehaviorId(String behaviorId) {
		this.behaviorId = behaviorId;
	}

	public Date getBizTime() {
		return this.bizTime;
	}
	public void setBizTime(Date bizTime) {
		this.bizTime = bizTime;
	}

	public String getHavanaUserId() {
		return this.havanaUserId;
	}
	public void setHavanaUserId(String havanaUserId) {
		this.havanaUserId = havanaUserId;
	}

	public String getOutBizNo() {
		return this.outBizNo;
	}
	public void setOutBizNo(String outBizNo) {
		this.outBizNo = outBizNo;
	}

	public Long getPayAmount() {
		return this.payAmount;
	}
	public void setPayAmount(Long payAmount) {
		this.payAmount = payAmount;
	}

	public String getSceneCode() {
		return this.sceneCode;
	}
	public void setSceneCode(String sceneCode) {
		this.sceneCode = sceneCode;
	}

}
