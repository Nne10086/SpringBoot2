@ConfigurationProperties:配置绑定，自动读取文件名为application.properties的配置文件，用于需要绑定的类
内涵prefix属性，可指定文件中前缀，可自动给类中属性的属性名与文件中后缀一样的。
如（prefix = ""car"），锁定文件中前缀为car的，类中brand属性可以与为文件中car.brand绑定。
--自动赋值