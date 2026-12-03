package com.alipay.api.response;

import java.util.Date;
import com.alipay.api.internal.mapping.ApiField;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: datadigital.anttech.weather.historyforecast.query response.
 * 
 * @author auto create
 * @since 1.0, 2026-10-28 20:15:02
 */
public class DatadigitalAnttechWeatherHistoryforecastQueryResponse extends AlipayResponse {

	private static final long serialVersionUID = 7286199329346776527L;

	/** 
	 * false表示结果准备中，此时仅返回request_id和data_ready；true表示文件已生成，可使用download_url下载。
	 */
	@ApiField("data_ready")
	private Boolean dataReady;

	/** 
	 * 仅数据就绪时返回，下载内容为包含各子CSV的ZIP文件。链接有效期以url_expires_at为准。
	 */
	@ApiField("download_url")
	private String downloadUrl;

	/** 
	 * 提交历史预测查询时使用的原请求ID。
	 */
	@ApiField("request_id")
	private String requestId;

	/** 
	 * 仅数据就绪时返回，为当前下载链接的实际截止时间。新结果从发布完成起固定1小时有效，重复查询或重新签名不延长结果有效期，链接可能因凭证期限而提前失效。
	 */
	@ApiField("url_expires_at")
	private Date urlExpiresAt;

	public void setDataReady(Boolean dataReady) {
		this.dataReady = dataReady;
	}
	public Boolean getDataReady( ) {
		return this.dataReady;
	}

	public void setDownloadUrl(String downloadUrl) {
		this.downloadUrl = downloadUrl;
	}
	public String getDownloadUrl( ) {
		return this.downloadUrl;
	}

	public void setRequestId(String requestId) {
		this.requestId = requestId;
	}
	public String getRequestId( ) {
		return this.requestId;
	}

	public void setUrlExpiresAt(Date urlExpiresAt) {
		this.urlExpiresAt = urlExpiresAt;
	}
	public Date getUrlExpiresAt( ) {
		return this.urlExpiresAt;
	}

}
