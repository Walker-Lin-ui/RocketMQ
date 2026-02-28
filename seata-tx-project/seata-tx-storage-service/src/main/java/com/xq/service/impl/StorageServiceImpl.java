package com.xq.service.impl;


import com.xq.dao.StorageDao;
import com.xq.service.StorageService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


@Service
@Slf4j
public class StorageServiceImpl implements StorageService {


    @Autowired
    private StorageDao storageDao;

    /**
     * 扣减库存
     * @param productId
     * @param count
     */
    @Override
    public void decrease(Long productId, Integer count) {
        log.info("-------->storage-service中扣减库存");
        storageDao.decrease(productId, count);
    }
}