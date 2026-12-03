package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * null
 *
 * @author auto create
 * @since 1.0, 2026-11-10 21:48:00
 */
public class VideoItem extends AlipayObject {

	private static final long serialVersionUID = 4481325927753753268L;

	/**
	 * afts文件ID
	 */
	@ApiField("afts_id")
	private String aftsId;

	/**
	 * 视频时长（秒）
	 */
	@ApiField("duration")
	private Long duration;

	/**
	 * 视频大小（px）
	 */
	@ApiField("height")
	private String height;

	/**
	 * 视频大小（byte）
	 */
	@ApiField("size")
	private Long size;

	/**
	 * 封面链接
	 */
	@ApiField("thumb_url")
	private String thumbUrl;

	/**
	 * 视频ID
	 */
	@ApiField("video_id")
	private Long videoId;

	/**
	 * 视频格式
	 */
	@ApiField("video_pattern")
	private String videoPattern;

	/**
	 * 视频链接
	 */
	@ApiField("video_url")
	private String videoUrl;

	/**
	 * 视频宽度（px）
	 */
	@ApiField("width")
	private Long width;

	public String getAftsId() {
		return this.aftsId;
	}
	public void setAftsId(String aftsId) {
		this.aftsId = aftsId;
	}

	public Long getDuration() {
		return this.duration;
	}
	public void setDuration(Long duration) {
		this.duration = duration;
	}

	public String getHeight() {
		return this.height;
	}
	public void setHeight(String height) {
		this.height = height;
	}

	public Long getSize() {
		return this.size;
	}
	public void setSize(Long size) {
		this.size = size;
	}

	public String getThumbUrl() {
		return this.thumbUrl;
	}
	public void setThumbUrl(String thumbUrl) {
		this.thumbUrl = thumbUrl;
	}

	public Long getVideoId() {
		return this.videoId;
	}
	public void setVideoId(Long videoId) {
		this.videoId = videoId;
	}

	public String getVideoPattern() {
		return this.videoPattern;
	}
	public void setVideoPattern(String videoPattern) {
		this.videoPattern = videoPattern;
	}

	public String getVideoUrl() {
		return this.videoUrl;
	}
	public void setVideoUrl(String videoUrl) {
		this.videoUrl = videoUrl;
	}

	public Long getWidth() {
		return this.width;
	}
	public void setWidth(Long width) {
		this.width = width;
	}

}
