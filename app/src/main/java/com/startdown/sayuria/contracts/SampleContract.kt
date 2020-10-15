package com.startdown.sayuria.contracts

import com.startdown.sayuria.presenters.BasePresenter
import com.startdown.sayuria.presenters.SamplePresenter

public class SampleContract {
    public interface Presenter: BasePresenter{

    }

    public interface View: BaseView<SamplePresenter>{

    }
}