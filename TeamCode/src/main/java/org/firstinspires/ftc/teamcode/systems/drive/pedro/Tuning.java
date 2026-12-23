package org.firstinspires.ftc.teamcode.systems.drive.pedro;
import com.pedropathing.tuning.autotune.Tuner;
import com.pedropathing.tuning.autotune.Procedure;
import org.firstinspires.ftc.teamcode.systems.drive.pedro.procedures.MecanumTuner;

public class Tuning {
    @Tuner
    public static Procedure mecanumTuner() {
        return new MecanumTuner();
    }
}
