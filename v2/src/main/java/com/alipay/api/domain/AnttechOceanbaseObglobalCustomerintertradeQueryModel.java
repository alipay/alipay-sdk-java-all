package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 查询客户关联交易及经营主体
 *
 * @author auto create
 * @since 1.0, 2026-11-02 10:43:00
 */
public class AnttechOceanbaseObglobalCustomerintertradeQueryModel extends AlipayObject {

	private static final long serialVersionUID = 4377821445472147347L;

	/**
	 * 官网passportId；支持原始账号或与region一致的DO/OS前缀。服务端去除首尾空白和前缀后，账号须为1至62位字母、数字、下划线或连字符。
	 */
	@ApiField("passport_id")
	private String passportId;

	/**
	 * 客户所属站点：DOMESTIC为国内，OVERSEAS为海外。仅查询对应站点的精确账号绑定；传入DO/OS前缀时须与站点一致。
	 */
	@ApiField("region")
	private String region;

	public String getPassportId() {
		return this.passportId;
	}
	public void setPassportId(String passportId) {
		this.passportId = passportId;
	}

	public String getRegion() {
		return this.region;
	}
	public void setRegion(String region) {
		this.region = region;
	}

}
