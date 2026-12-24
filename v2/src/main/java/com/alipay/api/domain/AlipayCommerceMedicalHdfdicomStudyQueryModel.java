package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * study状态查询
 *
 * @author auto create
 * @since 1.0, 2026-12-24 18:03:02
 */
public class AlipayCommerceMedicalHdfdicomStudyQueryModel extends AlipayObject {

	private static final long serialVersionUID = 5154851799171573153L;

	/**
	 * 影像
	 */
	@ApiField("dicom_id")
	private Long dicomId;

	public Long getDicomId() {
		return this.dicomId;
	}
	public void setDicomId(Long dicomId) {
		this.dicomId = dicomId;
	}

}
