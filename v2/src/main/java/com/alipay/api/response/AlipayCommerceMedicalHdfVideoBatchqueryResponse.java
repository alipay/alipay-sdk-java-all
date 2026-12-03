package com.alipay.api.response;

import java.util.List;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;
import com.alipay.api.domain.VideoItem;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.commerce.medical.hdf.video.batchquery response.
 * 
 * @author auto create
 * @since 1.0, 2026-11-10 21:48:00
 */
public class AlipayCommerceMedicalHdfVideoBatchqueryResponse extends AlipayResponse {

	private static final long serialVersionUID = 3258771642832737163L;

	/** 
	 * null
	 */
	@ApiListField("items")
	@ApiField("video_item")
	private List<VideoItem> items;

	public void setItems(List<VideoItem> items) {
		this.items = items;
	}
	public List<VideoItem> getItems( ) {
		return this.items;
	}

}
