package com.alipay.api.response;

import com.alipay.api.internal.mapping.ApiField;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.social.base.lifecreation.shortplayshelf.set response.
 * 
 * @author auto create
 * @since 1.0, 2026-10-30 11:10:30
 */
public class AlipaySocialBaseLifecreationShortplayshelfSetResponse extends AlipayResponse {

	private static final long serialVersionUID = 4599848751285549742L;

	/** 
	 * 短剧唯一标识（剧库 ID，即 LCC ID）
	 */
	@ApiField("album_id")
	private String albumId;

	/** 
	 * 短剧上架操作审核拒绝原因
	 */
	@ApiField("reason")
	private String reason;

	/** 
	 * 上/下架操作状态
	 */
	@ApiField("status")
	private String status;

	public void setAlbumId(String albumId) {
		this.albumId = albumId;
	}
	public String getAlbumId( ) {
		return this.albumId;
	}

	public void setReason(String reason) {
		this.reason = reason;
	}
	public String getReason( ) {
		return this.reason;
	}

	public void setStatus(String status) {
		this.status = status;
	}
	public String getStatus( ) {
		return this.status;
	}

}
