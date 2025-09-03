package app;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;

@Controller
public class ExampleController {
    private static final Logger LOG = LoggerFactory.getLogger(ExampleController.class);

    @RequestMapping(value = "call", method = RequestMethod.POST)
    public ResponseEntity<String> callUser(@RequestBody CallDetails callDetails) {
        LOG.info("[call] Got JSON input: " + callDetails);

        CallResult callResult = new CallResult(callDetails, 0);

        try {
            LOG.info("Persisted CallResult of UI initiated call to the database: " + callResult.toString());
        } catch (Exception e) {
            LOG.error("The CallResult from the UI initiated call has failed to be persisted in the database. "
                            + "Please enter the details manually into the database. " + callResult.toString() + e.getMessage(),
                    e);
            return new ResponseEntity<String>(
                    "The CallResult from the UI initiated call failed to be persisted to the database: "
                            + callResult.toString(),
                    HttpStatus.INTERNAL_SERVER_ERROR);
        }

        return new ResponseEntity<String>("Call to " + callDetails.getPhoneNumber() + " has been initiated", HttpStatus.OK);
    }
}
