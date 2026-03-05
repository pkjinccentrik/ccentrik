sap.ui.define([
    "sap/ui/core/mvc/Controller",
    "jquery.sap.global"  // ✅ Correct module name
], function(Controller, jQuery) {  // ✅ Matches array indices exactly
    "use strict";
    return Controller.extend("jindal.controller.Main", {
        clicked: function() {
            jQuery.ajax("/stud", {
                type: 'GET',
                success: function(data) {
                    // Handle success
                },
                error: function(data) {
                    // Handle error
                }
            });
        }
    });
});
