@ApplicationModule(
    displayName = "Order Processing",
    allowedDependencies = {
        "paymentprocessing::events",
        "core::domainsharedkernel",
        "core::domainframework"
    }
)
package com.spyrosoft.springmodulithdemo.orderprocessing;

import org.springframework.modulith.ApplicationModule;