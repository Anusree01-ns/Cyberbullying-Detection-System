import uuid
from  flask import *
from database import *

api=Blueprint("api",__name__)

@api.route('/user_login')
def user_login():
    data={}
    username=request.args['username']
    password=request.args['pass']
    qry="select * from login inner join user using(login_id) where username='%s' and password='%s'"%(username,password)
    res=select(qry)
    if res:
        data['status']='success'
        data['view']=res
    else:
        data['status']='failed'
    
    print(data,'+""""""""""')
    return str(data)


# @api.route('/user_register')
# def user_register():
#     data={}
#     fname=request.args['first_name']
#     lname=request.args['last_name']
#     place=request.args['place']
#     phone=request.args['phone']
#     email=request.args['email']
#     gender=request.args['gender']
    
#     username=request.args['username']
#     password=request.args['pass']

#     qry="insert into login values(null,'%s','%s','user')"%(username,password)
#     res=insert(qry)
#     print(res,"lllllll"*100)

#     qry1="insert into user values(null,'%s','%s','%s','%s','%s','%s','%s')"%(res,fname,lname,place,phone,email,gender)
#     res1=insert(qry1)
#     print(res1,"ppppppppppppp"*100)
#     if res1:
#         data['status']='success'
#     else:
#         data['status']='failed'
    
#     print(data,'+""""""""""')
#     return str(data)

   


@api.route('/user_send_com')
def user_send_com():
    data={}
    id=request.args['id']
    comp=request.args['comp']
   
    
    
    qry="insert into complaint values(null,(select user_id from user where login_id='%s'),'%s','pending',curdate())"%(id,comp)
    res=insert(qry)

    if res:
        data['status']='success'
        data['data']=res
    else:
        data['status']='failed'
    
    print(data,'+""""""""""')
    return str(data)


# @api.route('/manage_post')
# def manage_post():
#     data={}
#     id=request.args['id']
#     post=request.args['post']
#     image=request.args['image']
   
    
    
#     qry="insert into post values(null,(select user_id from user where login_id='%s'),'%s','%s',curdate(),'pending')"%(id,post,image)
#     res=insert(qry)

#     if res:
#         data['status']='success'
#         # data['data']=res
#     else:
#         data['status']='failed'
    
#     print(data,'+""""""""""')
#     return str(data)

@api.route('/add_post', methods=['POST'])
def add_post():
    
    user_id = request.form.get('user_id')
    post = request.form.get('post')
    # cat_id = request.form.get('image')
    # title = request.form.get('title')
    # date = request.form.get('date')
    # description = request.form.get('description')
    image = request.files.get('image')
    print(image,"/////////////////")

    # if not all([user_id, title, date, description, image]):
    #     return jsonify({'error': 'Missing parameters'}), 400

    # # Process and save the data
    # # Example: Save image
    # image.save(f"{title}_{user_id}.jpg")

    # print(user_id,post,image)

    path='static/user_posts/'+str(uuid.uuid4())+image.filename
    image.save(path)

    qry="insert into post values(null,'%s','%s','%s',curdate(),curtime())"%(user_id,post,path)
    
    res=insert(qry)


    return jsonify({'message': 'Post added successfully'}), 200


@api.route('/user_register', methods=['POST'])
def user_register():
    
    first_name = request.form.get('first_name')
    last_name = request.form.get('last_name')
    place = request.form.get('place')
    phone = request.form.get('phone')
    email = request.form.get('email')
    gender = request.form.get('gender')
    username = request.form.get('username')
    password = request.form.get('pass')
    




    # cat_id = request.form.get('image')
    # title = request.form.get('title')
    # date = request.form.get('date')
    # description = request.form.get('description')
    image = request.files.get('image')
    print(image,"/////////////////")

    # if not all([user_id, title, date, description, image]):
    #     return jsonify({'error': 'Missing parameters'}), 400

    # # Process and save the data
    # # Example: Save image
    # image.save(f"{title}_{user_id}.jpg")

    # print(user_id,post,image)

    path='static/user_registration/'+str(uuid.uuid4())+image.filename
    image.save(path)

    qry="insert into login values(null,'%s','%s','user')"%(username,password)
    res1=insert(qry)



    qry="insert into user values(null,'%s','%s','%s','%s','%s','%s','%s','%s')"%(res1,first_name,last_name,place,phone,email,gender,path)
    res=insert(qry)


    return jsonify({'message': 'Post added successfully'}), 200




@api.route('/user_notification')
def user_notification():
    data={}
 
    qry="SELECT * FROM notification ORDER BY TIME DESC"
    res=select(qry)
    if res:
        data['status']='success'
        data['view']=res
        print(data['view'] ,"///////////////////")
    else:
        data['status']='failed'
    
    print(data,'+""""""""""')
    return str(data)



@api.route('/user_view_compliant')
def user_view_compliant():
    data={}
    id=request.args['id']
    qry="select * from  complaint where user_id=(select user_id from user where login_id='%s')"%(id)
    res=select(qry)
    if res:
        data['status']='success'
        data['data']=res
   
    else:
        data['status']='failed'
    return str(data)



@api.route('/user_view_post')
def user_view_post():
    data={}
    id=request.args['id']
    qry = "SELECT * FROM post WHERE user_id=(SELECT user_id FROM user WHERE login_id='%s') ORDER BY date DESC, time DESC" % (id)
    res=select(qry)
    if res:
        data['status']='success'
        data['data']=res
   
    else:
        data['status']='failed'
    print(data,"**********")
    return str(data)

@api.route('/view_other_post')
def view_other_post():
    data={}
    id=request.args['id']
    # qry="select * from  post where user_id=(select user_id from user where login_id='%s')"%(id)
    qry = "SELECT * FROM post INNER JOIN user USING(user_id) ORDER BY date DESC, time DESC"
    res=select(qry)
    if res:
        data['status']='success'
        data['data']=res
   
    else:
        data['status']='failed'
    print(data,"NNNNNNNNNNNNNNNNNN")
    return str(data)



##############################################

@api.route('/comments',methods=['get','post'])
def comments():
    data={}
    id=request.args['id']
    
    
    qry2="select * from comment inner join user using(user_id) where post_id='%s' and type='normal'"%(id)
    res1=select(qry2)
    # print(res1,"/////////////////////////////////////////////////")
    if res1:
        data['status']="success"
        data['data']=res1
    else:
        data['status']='failed'

    data['method']="view"
    print(data,")))))))))))))))))")
        
    return str(data)










# =====================bullying   code==========================


# from predict import *


# @api.route('/comment',methods=['get','post'])
# def comment():
#     data={}
    
#     id=request.args['id']
#     user_id=request.args['userid']
#     login_id=request.args['loginid']
#     comment=request.args['comment']
#     # cmm = predictfn(comment)
#     import nltk
#     nltk.download('stopwords')
#     from sklearn.model_selection import train_test_split

#     # path1 = "E:\\New folder (7)\\cyber\\myapp\\cyberbullying-bdlstm.h5"
#     # path1="C://final_backup//Cyberbullying_Md_Bca//Cyber_web//cyberbullying-bdlstm.h5"
#     # path1 = "//cyberbullying-bdlstm.h5"
#     path1=r"C:\Users\siraj\OneDrive\Desktop\cyberbullying\cyberbullying-bdlstm.h5"
    

#     # path1 = "E:\\New folder (7)\\cyber\\cyber\\static\\cyberbullying_tweets.csv"
#     # path2 = "E:\\New folder (7)\\cyber\\myapp\\tokenizer.json"
#     path2=r"C:\Users\siraj\OneDrive\Desktop\cyberbullying\tokenizer.json"

#     import pandas as pd
#     import numpy as np
#     import matplotlib.pyplot as plt
#     import json

#     import tensorflow as tf
#     from tensorflow.keras.preprocessing.text import Tokenizer
#     from tensorflow.keras.preprocessing.sequence import pad_sequences
#     from tensorflow.keras.callbacks import EarlyStopping
    

#     model = tf.keras.Sequential([
#         tf.keras.layers.Embedding(2000, 64),  # embedding layer
#         tf.keras.layers.Bidirectional(tf.keras.layers.LSTM(64, dropout=0.2, recurrent_dropout=0.2)),  # LSTM layer
#         tf.keras.layers.Dropout(rate=0.2),  # dropout layer
#         tf.keras.layers.Dense(64, activation='swish'),  # fully connected layer
#         tf.keras.layers.Dense(1, activation='sigmoid')  # final layer
#     ])

#     model.compile(loss='binary_crossentropy', optimizer='adam', metrics=['accuracy', 'AUC'])

#     try:
#         model.load_weights(path1)

#     except Exception as e:
#         print("error ", e)

#     model.summary()
#     # model.load_model(path1)
#     print("ok")
 



#     import functools, re
#     import random

#     df = pd.read_csv(r"C:\Users\siraj\OneDrive\Desktop\cyberbullying\cyberbullying_tweettss.csv")
#     df.cyberbullying_type.value_counts().plot.barh(xlim=(7800, 8000))

#     stopwords = [i.lower() for i in nltk.corpus.stopwords.words('english') + [chr(i) for i in range(97, 123)]]
#     x = df.tweet_text.apply(lambda text: re.sub("\s+", " ", ' '.join([i for i in re.sub("[^9A-Za-z ]", "",re.sub("\\n", "",re.sub("\s+", " ",re.sub(r'http\S+','',text.lower())))).split(" ") if i not in stopwords]))).values.astype(str)

#     y = df.cyberbullying_type != "not_cyberbullying"

#     x_train, x_val, y_train, y_val = train_test_split(x, y, test_size=0.4)
#     x_val, x_test, y_val, y_test = train_test_split(x_val, y_val, test_size=0.25)

#     tokenizer = tf.keras.preprocessing.text.Tokenizer(num_words=2000, oov_token="<OOV>")
#     tokenizer.fit_on_texts(x)
#     word_index = tokenizer.word_index

#     x_test = [comment]

#     x_test = pad_sequences(tokenizer.texts_to_sequences(x_test), maxlen=100, padding='post', truncating='post')

#     y_pred = model.predict(x_test).round().T[0]

#     print(y_pred[0])

#     if y_pred[0] == 0.0:
#         b = "Not Bullying"
#         qry1="insert into comment values(null,'%s','%s','%s','normal')"%(id,user_id,comment)
#         res=insert(qry1)
#         if res:
#             data['status']="success"
#         print(b)
#     else:
#         b = "Bullying Words"
#         qry="insert into comment values(null,'%s','%s','%s','bullying')"%(id,user_id,comment)
#         res1=insert(qry)
#         if res1:
#             data['status']="bullying"
#         print(b,"bbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbb")
#     qry2="SELECT COUNT(*) as cc FROM COMMENT  WHERE TYPE = 'bullying' AND user_id = '%s'"%(user_id)
#     res2=select(qry2)
#     aa=res2[0]['cc']
#     print(login_id,"///////////////'''''///////////////////////")
#     if aa<3:
#         print(res2)
#     else:
#         qry3="update login set usertype='blocked' where login_id='%s'"%(login_id)
#         res2=update(qry3)
#         if res2:
#             data['status']="failed"
#     data['method']="comment"
    
    
#     return str(data)






# ===========================new code=====================


from rapid import *
@api.route('/comment',methods=['get','post'])
def comment():
    data={}
    
    id=request.args['id']
    user_id=request.args['userid']
    login_id=request.args['loginid']
    comment=request.args['comment']
    result=check_bullying(comment)
    print(result,"---"*100)


    if result=="Not Bullying":
        b = "Not Bullying"
        qry1="insert into comment values(null,'%s','%s','%s','normal')"%(id,user_id,comment)
        res=insert(qry1)
        if res:
            data['status']="success"
    else:
        b = "Bullying Words"
        qry="insert into comment values(null,'%s','%s','%s','bullying')"%(id,user_id,comment)
        res1=insert(qry)
        if res1:
            data['status']="bullying"

    qry2="SELECT COUNT(*) as cc FROM COMMENT  WHERE TYPE = 'bullying' AND user_id = '%s'"%(user_id)
    res2=select(qry2)
    aa=res2[0]['cc']
    print(login_id,"///////////////'''''///////////////////////")
    if aa<3:
        print(res2)
    else:
        qry3="update login set usertype='blocked' where login_id='%s'"%(login_id)
        res2=update(qry3)
        if res2:
            data['status']="failed"
    data['method']="comment"

    return str(data)











@api.route('/updatedelete',methods=['get','post'])
def updatedelete():
    data={}
    id=request.args['id']

    qry="delete from post where post_id='%s'"%(id)
    res=delete(qry)
    if res:
        data['status']="ok"
    return str(data)



@api.route('/upd',methods=['get','post'])
def up():
    data={}
    
    id=request.form['id']
    p_post=request.form['ppost']
    path=request.files['image']
    img="static/images/"+str(uuid.uuid4())+path.filename
    path.save(img)
    
    print(p_post,"/////////////////////////////////////")
    
    
    qry="update post set p_post='%s',path='%s' where post_id='%s'"%(p_post,img,id)
    print(qry)
    res=update(qry)
    print(res,'////////////////////////////////////////////')
    if res:
        data['status']="success"
        
    return str(data)

    


# @api.route('/update',methods=['get','post'])
# def update():
#     data={}
#     id=request.args['id']
    
#     qry="select * from post where post_id='%s'"%(id)
#     res=select(qry)
#     if res:
#         data['status']="success"
#         data['data']=res
#     return str(data)




@api.route('/chat',methods=['get','post'])
def chat():
    data={}
    
    chat=request.args['chat']
    receiver_id=request.args['id']
    sender_id=request.args['user_id']
    
    print(sender_id,'/////////////////////////////////////////////////')
    
    
    qry="insert into chat values(null,'%s','%s','%s',now())"%(sender_id,receiver_id,chat)
    res=insert(qry)
    if res:
        data['status']="success"
        
        data['method']="done"
        
        
        
    return str(data)



@api.route('/viewchat')
def viewchat():
    user_id=request.args['user_id']
    receiver_id=request.args['id']

    
    data={}


    f="SELECT * FROM chat WHERE sender_id='%s' AND receiver_id='%s' UNION SELECT * FROM chat WHERE sender_id='%s' AND receiver_id='%s' ORDER BY date"%(user_id,receiver_id,receiver_id,user_id)
    rg=select(f)
    if rg:
        data['status']="success"
        data['data']=rg
        data['method']="view"
        

    
    

    return str(data)  



# @api.route('/recentchat')
# def recentchat():
#     data={}
#     id=request.args['id']

#     qry="select * from user"
#     res=select(qry)
#     print(res,'///////////////////////////////////////////////////')
#     if res:
#         data['status']="success"
        
#         data['data']=res
        
#     return str(data)



@api.route('/recentchat')
def recentchat():
    data={}
    
    id=request.args['id']
    
    # q="SELECT * FROM user INNER JOIN chat ON user.user_id = chat.sender_id group by user.fname where user.user_id='%s'"%(id)
    # q="SELECT user.*, COUNT(chat.chat_id) AS chat_count FROM USER inner JOIN chat ON user.user_id = chat.receiver_id WHERE user.user_id = '%s' GROUP BY user.user_id, user.fname"%(id)

    
    # q="SELECT chat.*, user.user_id FROM chat INNER JOIN USER ON chat.sender_id = user.user_id WHERE (chat.sender_id = '%s') ORDER BY chat.time"%(id)
    # q="SELECT chat.*, user.* FROM chat INNER JOIN user ON chat.receiver_id = user.user_id  o  chat.sender_id = user.user_id WHERE chat.sender_id='%s' or chat.receiver_id='%s' GROUP BY sender_id,receiver_id  ORDER BY chat.time"%(id,id)
    # q="SELECT * FROM chat WHERE sender_id='%s' AND receiver_id='%s' UNION SELECT * FROM chat WHERE sender_id='%s' AND receiver_id='%s' ORDER BY time"%(id,id,id,id)
    # q="SELECT chat.*, user.* FROM chat INNER JOIN user ON (chat.sender_id = user.user_id OR chat.receiver_id = user.user_id) WHERE chat.sender_id = '%s' AND chat.receiver_id = '%s' UNION SELECT chat.*, user.* FROM chat INNER JOIN user ON (chat.sender_id = user.user_id OR chat.receiver_id = user.user_id) WHERE chat.sender_id = '%s' AND cORDER BY chat.time"%(id,id,id,id)


    
    # q="SELECT chat.*, user.* FROM chat INNER JOIN USER ON (chat.receiver_id = user.user_id OR chat.sender_id = user.user_id) WHERE chat.sender_id ='%s' OR chat.receiver_id ='%s' GROUP BY chat.sender_id, chat.receiver_id ORDER BY chat.time"%(id,id)
    
    
    # q="SELECT  chat.receiver_id FROM chat INNER JOIN USER ON (chat.sender_id = user.user_id OR chat.receiver_id = user.user_id) WHERE (chat.sender_id = '%s' OR chat.receiver_id = '%s') AND chat.chat_id != '%s'"%(id,id,id)
    
    q="SELECT user.* FROM USER WHERE user.user_id IN (SELECT DISTINCT chat.sender_id FROM chat WHERE chat.receiver_id = '%s' UNION SELECT DISTINCT chat.receiver_id FROM chat WHERE chat.sender_id = '%s')"%(id,id)


    res=select(q)
    
    print(res,"/////////////////////////////////////////////////")
    if res:
        data['status']="success"
        data['data']=res
    return str(data)




@api.route("/warning",methods=['post','get'])
def warning():
    data={}
    id=request.args['user_id']
    qry="SELECT COUNT(*) as cc FROM COMMENT WHERE TYPE = 'bullying' AND user_id = '%s';"%(id)
    res=select(qry)
    if res:
        data['status']="success"
        data['data']=res
    else:
        data['status']="failed"
    data['method']="warning"
    return str(data)



@api.route('/blockuser')
def blockuser():
    data={}
    id=request.args['login_id']
    qry="update login set user_type='blocked' where login_id='%s'"%(id)
    res=update(qry)
    if res:
        data['status']="good"

    
    
    
    
# @api.route('/chatnew')
# def chatnew():
#     data={}
#     sender_id=request.args['sender_id']
#     receiver_id=request.args['receiver_id']
#     message=request.args['chat']
    
#     qry="insert into chat values(null,'%s','user','%s','user','%s',curdate(),curtime())"%(sender_id,receiver_id,message)
#     res=insert(qry)
#     if res:
#         data['status']="success"
#     data['method']="done"
#     return str(data)




# @api.route('/viewchat1')
# def viewchatashaworker():
#     user_id=request.args['sender_id']
#     print(type(user_id))
#     receiver_id=request.args['receiver_id']

    
#     data={}


#     f="SELECT * FROM chat WHERE sender_id='%s' AND receiver_id='%s' UNION SELECT * FROM chat WHERE sender_id='%s' AND receiver_id='%s' ORDER BY time "%(user_id,receiver_id,receiver_id,user_id)
#     rg=select(f)
#     if rg:
       
#         data['status']="success"
#         data['data']=rg
#         data['method']="view"

    
    

#     return str(data) 






# @api.route('/recentchatnew')
# def recentchatnew():
#     data={}
#     sender_id=request.args['sender_id']
#     receiver_id=request.args['receiver_id']
#     message=request.args['chat']
    
#     qry="insert into chat values(null,'%s','user','%s','user','%s',curdate(),curtime())"%(sender_id,receiver_id,message)
#     res=insert(qry)
#     if res:
#         data['status']="success"
#     data['method']="done"
#     return str(data) 



# @api.route('/viewchatrecent')
# def viewchatrecent():
#     user_id=request.args['sender_id']
#     print(type(user_id))
#     receiver_id=request.args['receiver_id']

    
#     data={}


#     f="SELECT * FROM chat WHERE sender_id='%s' AND receiver_id='%s' UNION SELECT * FROM chat WHERE sender_id='%s' AND receiver_id='%s' ORDER BY time"%(user_id,receiver_id,receiver_id,user_id)
#     rg=select(f)
#     if rg:
       
#         data['status']="success"
#         data['data']=rg
#         data['method']="view"

    
    

#     return str(data) 



# @api.route('/users')
# def users():
#     data={}
#     qry="select * from user"
#     res=select(qry)
#     if res:
#         data['status']="success"
#         data['data']=res
#     data['method']="users"
#     return str(data)



# @api.route('/forgotpass')
# def forgot():
#     data={}
#     forgot=request.args['content']
        
#     qry="select * from user inner join login using(login_id) where email='%s' or phone='%s' or username='%s'"%(forgot,forgot,forgot)
#     res=select(qry)
#     print(res,"///////////////////////////////////////")
#     if res:
#         data['status']="success"
#         data['data']=res
#     else:
#         data['status']="failed"
#     return str(data)



# @api.route('/accountrecovery')
# def accountrecovery():
#     data={}
#     newpass=request.args['newpass']
#     confirmpass=request.args['confirmpass']
#     id=request.args['id']
#     if newpass==confirmpass:
#         qry="update login set password='%s' where login_id='%s'"%(confirmpass,id)
#         res=edit(qry)
#         if res:
#             data['status']="success"
#     else:
#         data['status']="failed"
#     return str(data)
            
# @api.route('/adminnoti')
# def adminnoti():
#     data={}
#     qry="select * from notifications where date=curdate()"
#     res=select(qry)
#     if res:
#         data['data']=res
#         data['status']="success"
#     else:
#         data['status']="failed"
#     return str(data)