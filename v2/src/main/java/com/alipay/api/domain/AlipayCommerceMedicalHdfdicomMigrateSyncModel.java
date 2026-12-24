package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * dicom数据同步
 *
 * @author auto create
 * @since 1.0, 2026-12-24 18:01:06
 */
public class AlipayCommerceMedicalHdfdicomMigrateSyncModel extends AlipayObject {

	private static final long serialVersionUID = 5519786231216147555L;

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
