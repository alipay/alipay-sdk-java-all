package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 好大夫医带患小B模式获取报到码短链
 *
 * @author auto create
 * @since 1.0, 2026-11-27 17:48:02
 */
public class AlipayCommerceMedicalPromotionlinkGetModel extends AlipayObject {

	private static final long serialVersionUID = 8443747331865319232L;

	/**
	 * 好大夫医生ID
	 */
	@ApiField("doctor_id")
	private String doctorId;

	/**
	 * 小B用户ID
	 */
	@ApiField("promotion_u_id")
	private String promotionUId;

	/**
	 * 服务商编码
	 */
	@ApiField("provider_code")
	private String providerCode;

	public String getDoctorId() {
		return this.doctorId;
	}
	public void setDoctorId(String doctorId) {
		this.doctorId = doctorId;
	}

	public String getPromotionUId() {
		return this.promotionUId;
	}
	public void setPromotionUId(String promotionUId) {
		this.promotionUId = promotionUId;
	}

	public String getProviderCode() {
		return this.providerCode;
	}
	public void setProviderCode(String providerCode) {
		this.providerCode = providerCode;
	}

}
