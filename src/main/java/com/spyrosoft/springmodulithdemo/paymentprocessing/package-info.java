@ApplicationModule(
    displayName = "Payment Processing",
    allowedDependencies = {
        "core::domainsharedkernel",
        "core::domainframework"
    }
)
package com.spyrosoft.springmodulithdemo.paymentprocessing;

import org.springframework.modulith.ApplicationModule;