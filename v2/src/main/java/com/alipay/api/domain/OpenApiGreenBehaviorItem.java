package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * null
 *
 * @author auto create
 * @since 1.0, 2026-11-11 20:32:58
 */
public class OpenApiGreenBehaviorItem extends AlipayObject {

	private static final long serialVersionUID = 5367753388648688195L;

	/**
	 * 行为ID
	 */
	@ApiField("behavior_id")
	private String behaviorId;

	/**
	 * 行为名称
	 */
	@ApiField("behavior_name")
	private String behaviorName;

	/**
	 * 行为发生时间
	 */
	@ApiField("behavior_time")
	private String behaviorTime;

	/**
	 * 行为类型: 包含但不限于:巴士(BUS)/地铁(SUBWAY)等, 仅用作分类, 无强制绑定
	 */
	@ApiField("behavior_type")
	private String behaviorType;

	/**
	 * 业务单编号
	 */
	@ApiField("biz_order_id")
	private String bizOrderId;

	/**
	 * 碳排放值, 单位：g
	 */
	@ApiField("carbon_value")
	private Long carbonValue;

	/**
	 * 平台编码
	 */
	@ApiField("platform_code")
	private String platformCode;

	/**
	 * 建议积分
	 */
	@ApiField("suggest_score")
	private Long suggestScore;

	public String getBehaviorId() {
		return this.behaviorId;
	}
	public void setBehaviorId(String behaviorId) {
		this.behaviorId = behaviorId;
	}

	public String getBehaviorName() {
		return this.behaviorName;
	}
	public void setBehaviorName(String behaviorName) {
		this.behaviorName = behaviorName;
	}

	public String getBehaviorTime() {
		return this.behaviorTime;
	}
	public void setBehaviorTime(String behaviorTime) {
		this.behaviorTime = behaviorTime;
	}

	public String getBehaviorType() {
		return this.behaviorType;
	}
	public void setBehaviorType(String behaviorType) {
		this.behaviorType = behaviorType;
	}

	public String getBizOrderId() {
		return this.bizOrderId;
	}
	public void setBizOrderId(String bizOrderId) {
		this.bizOrderId = bizOrderId;
	}

	public Long getCarbonValue() {
		return this.carbonValue;
	}
	public void setCarbonValue(Long carbonValue) {
		this.carbonValue = carbonValue;
	}

	public String getPlatformCode() {
		return this.platformCode;
	}
	public void setPlatformCode(String platformCode) {
		this.platformCode = platformCode;
	}

	public Long getSuggestScore() {
		return this.suggestScore;
	}
	public void setSuggestScore(Long suggestScore) {
		this.suggestScore = suggestScore;
	}

}
