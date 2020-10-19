/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package utils.Common;

import com.fatboyindustrial.gsonjodatime.Converters;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.io.IOException;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import org.apache.commons.net.ntp.NTPUDPClient;
import org.apache.commons.net.ntp.NtpV3Packet;
import org.apache.commons.net.ntp.TimeInfo;
import org.joda.time.DateTime;
import utils.Interfaces.Job;

/**
 *
 * @author nguyen huu duc
 */
public class CountDownTimer {

    private Timer timer;
    private boolean isStop = false;

    public CountDownTimer() {

    }

    public DateTime getAutomicTime() {
        try {
            String TIME_SERVER = "1.vn.pool.ntp.org";
            NTPUDPClient timeClient = new NTPUDPClient();
            InetAddress inetAddress = InetAddress.getByName(TIME_SERVER);
            TimeInfo timeInfo = timeClient.getTime(inetAddress);
            NtpV3Packet message = timeInfo.getMessage();
            long serverTime = message.getTransmitTimeStamp().getTime();
            DateTime time = new DateTime(serverTime);
            return time;
        } catch (UnknownHostException ex) {
            System.out.println("Unknown host exception: ");
        } catch (IOException ex) {
            System.out.println("Error when transfer data" + ex.getLocalizedMessage());
        }
        return null;
    }

    public DateTime setStartCountDownAfter(int second) {
        DateTime start = getAutomicTime().plusSeconds(second);
        return start;
    }

    public void startWithAction(int second, Job job) {
            timer = new Timer();
            timer.scheduleAtFixedRate(new TimerTask() {
                int seconds = second;

                @Override
                public void run() {
                    if (seconds > 0) {
                        seconds -= 1;
                    }
                    if (seconds == 0) {
                        isStop = true;
                        stop();
                        job.doAfter();
                        return;
                    }
                    job.doFirst();
                }
            }, 0, 1000);
    }

    public void stop() {
        if (timer != null) {
            timer.cancel();
            isStop = false;
        }
    }

    public boolean getStatus() {
        return isStop;
    }

    public Gson getGsonSerializeDateTime() {
        return Converters.registerDateTime(new GsonBuilder()).create();
    }
}

