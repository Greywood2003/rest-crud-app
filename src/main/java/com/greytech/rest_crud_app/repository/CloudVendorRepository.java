package com.greytech.rest_crud_app.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.greytech.rest_crud_app.model.CloudVendor;

public interface CloudVendorRepository extends JpaRepository<CloudVendor, String> {
}