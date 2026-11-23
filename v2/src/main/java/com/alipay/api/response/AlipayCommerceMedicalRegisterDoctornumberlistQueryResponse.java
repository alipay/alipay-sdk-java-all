package com.alipay.api.response;

import java.util.List;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;
import com.alipay.api.domain.RegisterClinic;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.commerce.medical.register.doctornumberlist.query response.
 * 
 * @author auto create
 * @since 1.0, 2026-11-18 15:15:01
 */
public class AlipayCommerceMedicalRegisterDoctornumberlistQueryResponse extends AlipayResponse {

	private static final long serialVersionUID = 7537722828449389499L;

	/** 
	 * 服务商编码
	 */
	@ApiField("isv_code")
	private String isvCode;

	/** 
	 * 平台编码
	 */
	@ApiField("platform_code")
	private String platformCode;

	/** 
	 * null
	 */
	@ApiListField("register_clinic_list")
	@ApiField("register_clinic")
	private List<RegisterClinic> registerClinicList;

	/** 
	 * 医生出诊日期及时间查询返回属性
	 */
	@ApiField("res_prop")
	private String resProp;

	public void setIsvCode(String isvCode) {
		this.isvCode = isvCode;
	}
	public String getIsvCode( ) {
		return this.isvCode;
	}

	public void setPlatformCode(String platformCode) {
		this.platformCode = platformCode;
	}
	public String getPlatformCode( ) {
		return this.platformCode;
	}

	public void setRegisterClinicList(List<RegisterClinic> registerClinicList) {
		this.registerClinicList = registerClinicList;
	}
	public List<RegisterClinic> getRegisterClinicList( ) {
		return this.registerClinicList;
	}

	public void setResProp(String resProp) {
		this.resProp = resProp;
	}
	public String getResProp( ) {
		return this.resProp;
	}

}
