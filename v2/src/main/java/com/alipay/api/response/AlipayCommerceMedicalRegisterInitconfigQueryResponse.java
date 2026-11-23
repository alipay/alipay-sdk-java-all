package com.alipay.api.response;

import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.domain.HisMemberCardConfDTO;
import com.alipay.api.domain.HisPayConfDTO;
import com.alipay.api.domain.RegisterPatientConfDTO;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.commerce.medical.register.initconfig.query response.
 * 
 * @author auto create
 * @since 1.0, 2026-11-20 18:44:54
 */
public class AlipayCommerceMedicalRegisterInitconfigQueryResponse extends AlipayResponse {

	private static final long serialVersionUID = 2628687376339118715L;

	/** 
	 * 按服务商和医院维度返回的就诊卡、费别及监护人配置。
	 */
	@ApiField("his_member_card_conf")
	private HisMemberCardConfDTO hisMemberCardConf;

	/** 
	 * 按服务商和医院维度返回的支付配置。
	 */
	@ApiField("his_pay_conf")
	private HisPayConfDTO hisPayConf;

	/** 
	 * 号源来源名称
	 */
	@ApiField("isv_source_name")
	private String isvSourceName;

	/** 
	 * H5页面开关配置的JSON序列化字符串，键为页面名称、值为开关值；对应代码pageH5Switch(JSONObject)，代码接入时需显式JSON序列化。
	 */
	@ApiField("page_h_5_switch")
	private String pageH5Switch;

	/** 
	 * 挂号患者配置
	 */
	@ApiField("register_patient_conf")
	private RegisterPatientConfDTO registerPatientConf;

	/** 
	 * 挂号就诊人使用场景码
	 */
	@ApiField("register_patient_scene_code")
	private String registerPatientSceneCode;

	public void setHisMemberCardConf(HisMemberCardConfDTO hisMemberCardConf) {
		this.hisMemberCardConf = hisMemberCardConf;
	}
	public HisMemberCardConfDTO getHisMemberCardConf( ) {
		return this.hisMemberCardConf;
	}

	public void setHisPayConf(HisPayConfDTO hisPayConf) {
		this.hisPayConf = hisPayConf;
	}
	public HisPayConfDTO getHisPayConf( ) {
		return this.hisPayConf;
	}

	public void setIsvSourceName(String isvSourceName) {
		this.isvSourceName = isvSourceName;
	}
	public String getIsvSourceName( ) {
		return this.isvSourceName;
	}

	public void setPageH5Switch(String pageH5Switch) {
		this.pageH5Switch = pageH5Switch;
	}
	public String getPageH5Switch( ) {
		return this.pageH5Switch;
	}

	public void setRegisterPatientConf(RegisterPatientConfDTO registerPatientConf) {
		this.registerPatientConf = registerPatientConf;
	}
	public RegisterPatientConfDTO getRegisterPatientConf( ) {
		return this.registerPatientConf;
	}

	public void setRegisterPatientSceneCode(String registerPatientSceneCode) {
		this.registerPatientSceneCode = registerPatientSceneCode;
	}
	public String getRegisterPatientSceneCode( ) {
		return this.registerPatientSceneCode;
	}

}
