package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 纷享销客非DBaaS投标任务事件同步
 *
 * @author auto create
 * @since 1.0, 2026-12-11 10:38:05
 */
public class AnttechOceanbaseObglobalFxiaoketenderSyncModel extends AlipayObject {

	private static final long serialVersionUID = 6268336334947247879L;

	/**
	 * 投标事件
	 */
	@ApiField("tender_event")
	private FxiaokeTenderEvent tenderEvent;

	public FxiaokeTenderEvent getTenderEvent() {
		return this.tenderEvent;
	}
	public void setTenderEvent(FxiaokeTenderEvent tenderEvent) {
		this.tenderEvent = tenderEvent;
	}

}
