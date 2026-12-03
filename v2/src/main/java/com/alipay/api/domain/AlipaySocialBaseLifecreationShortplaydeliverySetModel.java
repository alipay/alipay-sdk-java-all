package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 短剧剧库投放配置
 *
 * @author auto create
 * @since 1.0, 2026-10-29 11:22:34
 */
public class AlipaySocialBaseLifecreationShortplaydeliverySetModel extends AlipayObject {

	private static final long serialVersionUID = 1127646887139955616L;

	/**
	 * 短剧唯一标识（剧库 ID，即 LCC ID）
	 */
	@ApiField("album_id")
	private String albumId;

	/**
	 * 投放渠道。0: 商家小程序
	 */
	@ApiField("channel")
	private Long channel;

	/**
	 * 短剧免费集数，取值范围：1～当前剧的总集数
	 */
	@ApiField("iaa_free_count")
	private Long iaaFreeCount;

	/**
	 * 当前广告创意投放商家小程序中商家侧剧 ID（bookid），用于关联线上在投创意。例：bookid = '4001462'
	 */
	@ApiField("merchant_album_id")
	private String merchantAlbumId;

	public String getAlbumId() {
		return this.albumId;
	}
	public void setAlbumId(String albumId) {
		this.albumId = albumId;
	}

	public Long getChannel() {
		return this.channel;
	}
	public void setChannel(Long channel) {
		this.channel = channel;
	}

	public Long getIaaFreeCount() {
		return this.iaaFreeCount;
	}
	public void setIaaFreeCount(Long iaaFreeCount) {
		this.iaaFreeCount = iaaFreeCount;
	}

	public String getMerchantAlbumId() {
		return this.merchantAlbumId;
	}
	public void setMerchantAlbumId(String merchantAlbumId) {
		this.merchantAlbumId = merchantAlbumId;
	}

}
