package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 场景变更事件咨询
 *
 * @author auto create
 * @since 1.0, 2026-11-18 11:10:16
 */
public class AlipayInsSceneOrderChangeConsultModel extends AlipayObject {

	private static final long serialVersionUID = 8881253656668612399L;

	/**
	 * 业务id（幂等单号
	 */
	@ApiField("biz_id")
	private String bizId;

	/**
	 * 咨询变更内容
	 */
	@ApiField("change_body_dto")
	private ChangeBodyDTO changeBodyDto;

	/**
	 * 变更场景
	 */
	@ApiField("change_scene")
	private String changeScene;

	/**
	 * 合作商标识
	 */
	@ApiField("partner_org_id")
	private String partnerOrgId;

	/**
	 * 预下单号
	 */
	@ApiField("pre_order_id")
	private String preOrderId;

	public String getBizId() {
		return this.bizId;
	}
	public void setBizId(String bizId) {
		this.bizId = bizId;
	}

	public ChangeBodyDTO getChangeBodyDto() {
		return this.changeBodyDto;
	}
	public void setChangeBodyDto(ChangeBodyDTO changeBodyDto) {
		this.changeBodyDto = changeBodyDto;
	}

	public String getChangeScene() {
		return this.changeScene;
	}
	public void setChangeScene(String changeScene) {
		this.changeScene = changeScene;
	}

	public String getPartnerOrgId() {
		return this.partnerOrgId;
	}
	public void setPartnerOrgId(String partnerOrgId) {
		this.partnerOrgId = partnerOrgId;
	}

	public String getPreOrderId() {
		return this.preOrderId;
	}
	public void setPreOrderId(String preOrderId) {
		this.preOrderId = preOrderId;
	}

}
