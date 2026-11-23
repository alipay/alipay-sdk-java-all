package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 外部商户预期任务奖励查询
 *
 * @author auto create
 * @since 1.0, 2026-11-13 14:34:31
 */
public class ZhimaCustomerGrowthTaskawardQueryModel extends AlipayObject {

	private static final long serialVersionUID = 5259935544724684182L;

	/**
	 * 本次获准访问的外部商户任务ID。
	 */
	@ApiField("behavior_id")
	private String behaviorId;

	/**
	 * 外部商户用户对应的淘宝用户ID，服务端校验绑定关系。
	 */
	@ApiField("havana_user_id")
	private String havanaUserId;

	/**
	 * 订单唯一号
	 */
	@ApiField("out_biz_no")
	private String outBizNo;

	public String getBehaviorId() {
		return this.behaviorId;
	}
	public void setBehaviorId(String behaviorId) {
		this.behaviorId = behaviorId;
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

}
