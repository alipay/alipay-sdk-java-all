package com.alipay.api.response;

import java.util.List;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;
import com.alipay.api.domain.WhiteListFailDetail;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.offline.provider.collaborate.devicebindwhitelist.batchcreate response.
 * 
 * @author auto create
 * @since 1.0, 2026-11-04 10:58:00
 */
public class AlipayOfflineProviderCollaborateDevicebindwhitelistBatchcreateResponse extends AlipayResponse {

	private static final long serialVersionUID = 1782993411722749397L;

	/** 
	 * 失败明细(逐SN失败原因,空批=全部成功)
	 */
	@ApiListField("fail_detail_list")
	@ApiField("white_list_fail_detail")
	private List<WhiteListFailDetail> failDetailList;

	/** 
	 * 本次操作成功数(ADD分支=加白数/CANCEL分支=取消数,均含幂等命中)
	 */
	@ApiField("success_count")
	private Long successCount;

	public void setFailDetailList(List<WhiteListFailDetail> failDetailList) {
		this.failDetailList = failDetailList;
	}
	public List<WhiteListFailDetail> getFailDetailList( ) {
		return this.failDetailList;
	}

	public void setSuccessCount(Long successCount) {
		this.successCount = successCount;
	}
	public Long getSuccessCount( ) {
		return this.successCount;
	}

}
