package com.alipay.api.response;

import com.alipay.api.internal.mapping.ApiField;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.offline.provider.device.relation.batchcreate response.
 * 
 * @author auto create
 * @since 1.0, 2026-11-27 14:43:18
 */
public class AlipayOfflineProviderDeviceRelationBatchcreateResponse extends AlipayResponse {

	private static final long serialVersionUID = 8132568427939147566L;

	/** 
	 * 新增设备数量
	 */
	@ApiField("insert_count")
	private Long insertCount;

	/** 
	 * 更新设备数量
	 */
	@ApiField("update_count")
	private Long updateCount;

	public void setInsertCount(Long insertCount) {
		this.insertCount = insertCount;
	}
	public Long getInsertCount( ) {
		return this.insertCount;
	}

	public void setUpdateCount(Long updateCount) {
		this.updateCount = updateCount;
	}
	public Long getUpdateCount( ) {
		return this.updateCount;
	}

}
