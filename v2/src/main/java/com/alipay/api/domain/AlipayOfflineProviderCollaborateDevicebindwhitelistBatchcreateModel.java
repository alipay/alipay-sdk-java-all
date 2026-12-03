package com.alipay.api.domain;

import java.util.List;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;

/**
 * 批量设备绑定白名单管理
 *
 * @author auto create
 * @since 1.0, 2026-11-04 10:54:13
 */
public class AlipayOfflineProviderCollaborateDevicebindwhitelistBatchcreateModel extends AlipayObject {

	private static final long serialVersionUID = 2556799942652231723L;

	/**
	 * 设备SN集合
	 */
	@ApiListField("device_sn_list")
	@ApiField("string")
	private List<String> deviceSnList;

	/**
	 * 用于判断当次操作是加白还是取消加白
	 */
	@ApiField("operate_type")
	private String operateType;

	public List<String> getDeviceSnList() {
		return this.deviceSnList;
	}
	public void setDeviceSnList(List<String> deviceSnList) {
		this.deviceSnList = deviceSnList;
	}

	public String getOperateType() {
		return this.operateType;
	}
	public void setOperateType(String operateType) {
		this.operateType = operateType;
	}

}
